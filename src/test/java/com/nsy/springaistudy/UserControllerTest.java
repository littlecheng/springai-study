//package com.nsy.springaistudy;
//
///**
// * @author littercheng
// * @Description TODO
// * @Date 2025/7/20 22:40
// */
//
//import com.nsy.springaistudy.controller.UserController;
//import com.nsy.springaistudy.service.my.UserService;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.setup.MockMvcBuilders;
//
//import static org.hamcrest.Matchers.is;
//import static org.mockito.Mockito.*;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@ExtendWith(MockitoExtension.class)
//class UserControllerTest {
//
//    @Mock
//    private UserService userService;
//
//    @InjectMocks
//    private UserController userController;
//
//    private MockMvc mockMvc;
//
//    @Test
//    void update_ShouldReturnSuccessResponse() throws Exception {
//        // Arrange
//        Long id = 1L;
//        String firstName = "John";
//        String lastName = "Doe";
//
//        mockMvc = MockMvcBuilders.standaloneSetup(userController).build();
//
//        // Act & Assert
//        mockMvc.perform(put("/{id}/{firstName}/{lastName}", id, firstName, lastName))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.status", is("success")));
//
//        verify(userService, times(1)).update(id, firstName, lastName);
//    }
//
//    @Test
//    void update_ShouldCallServiceWithCorrectParameters() throws Exception {
//        // Arrange
//        Long id = 2L;
//        String firstName = "Jane";
//        String lastName = "Smith";
//
//        mockMvc = MockMvcBuilders.standaloneSetup(userController).build();
//
//        // Act
//        mockMvc.perform(put("/{id}/{firstName}/{lastName}", id, firstName, lastName))
//                .andExpect(status().isOk());
//
//        // Assert
//        verify(userService).update(eq(id), eq(firstName), eq(lastName));
//    }
//}
