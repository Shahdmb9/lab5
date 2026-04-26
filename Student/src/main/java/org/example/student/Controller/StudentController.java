package org.example.student.Controller;


import org.example.student.ApiResponse.ApiResponse;
import org.example.student.Model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
public class StudentController {

    ArrayList<Student> students = new ArrayList<>();

    @GetMapping("/getAllStudents")
    public ArrayList<Student> getAllStudents(){
        return students;
    }


    @PostMapping("/addStudent")
    public ApiResponse addStudent(@RequestBody Student student){
        students.add(student);
        return new ApiResponse("Student added successfully");
    }


    @PutMapping("/updateStudent/{id}")
    public ApiResponse updateStudent(@PathVariable String id,@RequestBody Student student){
        for (int i = 0; i < students.size(); i++) {
            if(students.get(i).getId().equals(id)){
                students.set(i,student);
                return new ApiResponse("Student updated successfully");
            }
        }

        return new ApiResponse("Student not found");
    }


    @DeleteMapping("/deleteStudent/{id}")
    public ApiResponse deleteStudent(@PathVariable String id){
        for(Student student:students){
            if(student.getId().equals(id)){
                students.remove(student);
                return new ApiResponse("Student deleted successfully");
            }
        }
        return new ApiResponse("Student not found");
    }


    @GetMapping("/studentClassify/{id}")
    public ApiResponse studentClassify(@PathVariable String id){
        for(Student student:students){
            if(student.getId().equals(id)){
                if(student.getGPA()>4.5)
                    return new ApiResponse("First honor degree");
                else if (student.getGPA()>4.25)
                    return new ApiResponse("Second honor degree");
                else if (student.getGPA()>3.25)
                    return new ApiResponse("Third honor degree");
                else if(student.getGPA()>2.5)
                    return new ApiResponse("Faild");
            }
        }
        return new ApiResponse("Student not found");
    }

    @GetMapping("/getStudentsWithHigherGPA")
    public ArrayList<Student> getStudentsByGPA(){
        ArrayList<Student> studentsGPA = new ArrayList<>();
        double sum=0;
        for(Student student:students){
            sum+=student.getGPA();
        }
        double avg=sum/students.size();

        for(Student student:students){
            if(student.getGPA()>avg)
                studentsGPA.add(student);
        }
        return studentsGPA;
    }




}
