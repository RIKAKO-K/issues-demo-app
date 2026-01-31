package com.example.demo.web.issue

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

class IssueForm {

    @field:NotBlank
    @field:Size(max = 256)
    var summary: String? = null

    @field:NotBlank
    @field:Size(max = 256)
    var description: String? = null
}