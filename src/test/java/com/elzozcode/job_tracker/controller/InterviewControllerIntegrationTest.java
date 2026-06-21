//package com.elzozcode.job_tracker.controller;
//
//import com.elzozcode.job_tracker.dtos.RegisterDto;
//import com.elzozcode.job_tracker.dtos.ScheduleInterviewDto;
//import com.elzozcode.job_tracker.entity.enums.UserType;
//import com.elzozcode.job_tracker.entity.*;
//import com.elzozcode.job_tracker.repositories.*;
//import com.elzozcode.job_tracker.security.JwtUtil;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.http.MediaType;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.time.LocalDateTime;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@SpringBootTest
//@AutoConfigureMockMvc
//@Transactional
//public class InterviewControllerIntegrationTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    @Autowired
//    private AuthRepository authRepository;
//
//    @Autowired
//    private CompanyRepository companyRepository;
//
//    @Autowired
//    private JobRepository jobRepository;
//
//    @Autowired
//    private JobApplicationRepository jobApplicationRepository;
//
//    @Autowired
//    private InterviewRepository interviewRepository;
//
//    @Autowired
//    private JwtUtil jwtUtil;
//
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//
//    private String companyToken;
//    private String userToken;
//    private Long jobApplicationId;
//    private Interview interview;
//
//    @BeforeEach
//    void setUp() {
//        authRepository.deleteAll();
//        companyRepository.deleteAll();
//        jobRepository.deleteAll();
//        jobApplicationRepository.deleteAll();
//        interviewRepository.deleteAll();
//
//        // Create company and user
//        Company company = new Company();
//        company.setName("Test Company");
//        company = companyRepository.save(company);
//
//        RegisterDto companyRegisterDto = new RegisterDto("companyUser", "company@example.com", "password", "Company User", UserType.COMPANY, "Test Company");
//        User companyUser = new User();
//        companyUser.setUsername(companyRegisterDto.getUsername());
//        companyUser.setEmail(companyRegisterDto.getEmail());
//        companyUser.setPassword(passwordEncoder.encode(companyRegisterDto.getPassword()));
//        companyUser.setFullName(companyRegisterDto.getFullName());
//        companyUser.setRole(com.elzozcode.job_tracker.entity.enums.Role.ROLE_COMPANY);
//        companyUser.setCompany(company);
//        companyUser = authRepository.save(companyUser);
//        companyToken = jwtUtil.generateToken(companyUser);
//
//        // Create regular user
//        RegisterDto userRegisterDto = new RegisterDto("testuser", "testuser@example.com", "password", "Test User", UserType.USER, null);
//        User user = new User();
//        user.setUsername(userRegisterDto.getUsername());
//        user.setEmail(userRegisterDto.getEmail());
//        user.setPassword(passwordEncoder.encode(userRegisterDto.getPassword()));
//        user.setFullName(userRegisterDto.getFullName());
//        user.setRole(com.elzozcode.job_tracker.entity.enums.Role.ROLE_USER);
//        user = authRepository.save(user);
//        userToken = jwtUtil.generateToken(user);
//
//        // Create job
//        Job job = new Job();
//        job.setJobTitle("Test Job");
//        job.setCompany(company);
//        job.setIsActive(true);
//        job = jobRepository.save(job);
//
//        // Create job application
//        JobApplication jobApplication = new JobApplication();
//        jobApplication.setUser(user);
//        jobApplication.setJob(job);
//        jobApplication = jobApplicationRepository.save(jobApplication);
//        jobApplicationId = jobApplication.getId();
//
//        // Create interview
//        interview = new Interview();
//        interview.setJobApplication(jobApplication);
//        interview.setInterviewDate(LocalDateTime.now().plusDays(7));
//        interviewRepository.save(interview);
//    }
//
//    @Test
//    void scheduleInterview_withCompanyToken_shouldScheduleInterview() throws Exception {
//        ScheduleInterviewDto dto = new ScheduleInterviewDto();
//        dto.setJobApplicationId(jobApplicationId);
//        dto.setInterviewDate(LocalDateTime.now().plusDays(10));
//        mockMvc.perform(post("/api/interviews/schedule")
//                        .header("Authorization", "Bearer " + companyToken)
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(dto)))
//                .andExpect(status().isCreated());
//    }
//
//    @Test
//    void scheduleInterview_withUserToken_shouldReturnForbidden() throws Exception {
//        ScheduleInterviewDto dto = new ScheduleInterviewDto();
//        dto.setJobApplicationId(jobApplicationId);
//        dto.setInterviewDate(LocalDateTime.now().plusDays(10));
//        mockMvc.perform(post("/api/interviews/schedule")
//                        .header("Authorization", "Bearer " + userToken)
//                        .contentType(MediaType.APPLICATION_JSON)
//                        .content(objectMapper.writeValueAsString(dto)))
//                .andExpect(status().isForbidden());
//    }
//
//    @Test
//    void getAllByUserId_withUserToken_shouldReturnInterviews() throws Exception {
//        mockMvc.perform(get("/api/interviews/user")
//                        .header("Authorization", "Bearer " + userToken))
//                .andExpect(status().isOk());
//    }
//
//    @Test
//    void getAllByCompanyId_withCompanyToken_shouldReturnInterviews() throws Exception {
//        mockMvc.perform(get("/api/interviews/company")
//                        .header("Authorization", "Bearer " + companyToken))
//                .andExpect(status().isOk());
//    }
//
//    @Test
//    void getInterviewById_withOwnedInterview_shouldReturnInterview() throws Exception {
//        mockMvc.perform(get("/api/interviews/" + interview.getId())
//                        .header("Authorization", "Bearer " + userToken))
//                .andExpect(status().isOk());
//    }
//}