package com.example.nameconcat;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class NameController {
    // Handle POST requests to /api/fullname
    @PostMapping("/fullname")
    public FullNameResponse getFullName(@RequestBody NameRequest request) {
        String fullName = request.getFirstName() + " " + request.getLastName();
        return new FullNameResponse(fullName);
    }

}

class NameRequest {
    private String firstName;
    private String lastName;

    // Needed for Spring to bind JSON
    public NameRequest() {
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}

class FullNameResponse {
    private String fullName;

    public FullNameResponse(String fullName) {
        this.fullName = fullName;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
}
