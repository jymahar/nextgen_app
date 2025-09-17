package com.example.demo.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.junit.jupiter.api.Test;


/**
 * Skeleton template for a controller test using MockMvc.
 *
 * You can use annotations from JUnit 5 such as @ParameterizedTest, @ValueSauce,
 * @CsvSource and @MethodSource for your test data.
 *
 * Example usage of mockMvc for a GET request
 * mockMvc.perform(get("/path-to-your-endpoint").param("your-query-param", param-value))
 *                 .andExpect(status().whateverStatusCodeYouExpect())
 *                 .andExpect(content().string("string-you-expect-in-response")).
 *                 .andExpect(jsonPath("$.jsonField").value("json-value-you-expect"));
 */
@SpringBootTest
@AutoConfigureMockMvc
class DemoControllerTest {
    @Autowired
    private MockMvc mockMvc;
    
    private final static String ERROR_MSG= "Input string must have at least 2 characters.";
    private final static String INPUT= "input";
   
    /*
     * Test valid use cases
     */
    @ParameterizedTest
    @CsvSource({
        "eloquent,loquen", // normal string
        "country, ountr",
        "ab,''",      // exactly 2 chars -> empty string
        "xyz, y",  // 3 chars-> y
        "java program, ava progra",// spaces
        "123%qwerty+,23%qwerty" // special chars
    })
    void testValidInputs(String input, String expected) throws Exception {
        mockMvc.perform(get("/remove")
                .param(INPUT, input))
                .andExpect(status().isOk())
                .andExpect(content().string(expected));
    }
    
    /*
     * Tests input
     * with 1 char and
     * empty input
     * @expected bad request response
     */
    @ParameterizedTest
    @ValueSource(strings = {"a", ""})
    void testInvalidInputs(String input) throws Exception {
        mockMvc.perform(get("/remove")
                .param(INPUT, input))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(ERROR_MSG));
    }
    

    /*
     * Tests missing input
     */
    @Test
    void testMissingParameter() throws Exception {
        mockMvc.perform(get("/remove"))
                .andExpect(status().isBadRequest());
               
    }  
    
    
  

}
