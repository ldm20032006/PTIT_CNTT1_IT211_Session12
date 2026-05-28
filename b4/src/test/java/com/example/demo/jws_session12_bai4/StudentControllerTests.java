package com.example.demo.jws_session12_bai4;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.system.CapturedOutput;
import org.springframework.boot.test.system.OutputCaptureExtension;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ExtendWith(OutputCaptureExtension.class)
class StudentControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getStudentByIdWhenMissingReturnsJson404AndLogsRequiredMessages(CapturedOutput output) throws Exception {
        mockMvc.perform(get("/api/students/{id}", 999L))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error", containsString("999")))
                .andExpect(jsonPath("$.status").value(404));

        assertThat(output.getOut())
                .contains("Entering controller method: StudentController.getStudentById(..)")
                .contains("Request received: GET /api/students/999")
                .contains("WARN")
                .contains("Service method StudentService.getStudentById(..) threw StudentNotFoundException: Student not found with id: 999")
                .contains("Controller method StudentController.getStudentById(..) executed in");
    }
}
