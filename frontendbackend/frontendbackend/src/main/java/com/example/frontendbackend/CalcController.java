package com.example.frontendbackend;
import java.util.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalcController {
    @GetMapping("/spiral")
    public List<Integer> spiral() {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        List<Integer> result = new ArrayList<>();
        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;
        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                result.add(matrix[top][i]);
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                result.add(matrix[i][right]);
            }
            right--;
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    result.add(matrix[bottom][i]);
                }
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result.add(matrix[i][left]);
                }
                left++;
            }
        }
        return result;
    }

    @GetMapping("/add/{a}/{b}")
    public String add(@PathVariable int a, @PathVariable int b){
        return "Addition: "+(a+b);
    }

    @GetMapping("/sub/{a}/{b}")
    public String sub(@PathVariable int a, @PathVariable int b){
        return "Subtraction: "+(a-b);
    }

    @GetMapping("/mul/{a}/{b}")
    public String mul(@PathVariable int a, @PathVariable int b){
        return "Multiplication: "+(a*b);
    }

    @GetMapping("/div/{a}/{b}")
    public String div(@PathVariable int a, @PathVariable int b){
        return "Division: "+(a/b);
    }

    @GetMapping("/pow/{a}/{b}")
    public String pow(@PathVariable double a, @PathVariable double b){
        return "Power: "+ Math.pow(a,b);
    }

    @GetMapping("/sqrt/{num}")
    public String sqrt(@PathVariable double num) {
        return "Square Root: " + Math.sqrt(num);
    }

    @GetMapping("/log/{num}")
    public String log(@PathVariable double num) {
        return "Log10: " + Math.log10(num);
    }

    @GetMapping("/sin/{angle}")
    public String sin(@PathVariable double angle) {
        return String.format("Sin: %.2f", Math.sin(Math.toRadians(angle)));
    }

    @GetMapping("/cos/{angle}")
    public String cos(@PathVariable double angle) {
        return String.format("Cos: %.2f", Math.cos(Math.toRadians(angle)));
    }

    @GetMapping("/tan/{angle}")
    public String tan(@PathVariable double angle) {
        return String.format("Tan: %.2f", Math.tan(Math.toRadians(angle)));
    }
}