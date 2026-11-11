package com.videoreach.publishing.review.dto;

import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

public class ReviewActionDTO implements Serializable {

    @NotBlank(message = "审核决定不能为空 (APPROVED, REJECTED, RE_EDIT)")
    private String decision; // APPROVED, REJECTED, RE_EDIT

    private String comment;
    private String reviewerId = "USR-OPERATOR-01";
    private String reviewerName = "张运营主管";

    public ReviewActionDTO() {}

    public String getDecision() { return decision; }
    public void setDecision(String decision) { this.decision = decision; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public String getReviewerId() { return reviewerId; }
    public void setReviewerId(String reviewerId) { this.reviewerId = reviewerId; }

    public String getReviewerName() { return reviewerName; }
    public void setReviewerName(String reviewerName) { this.reviewerName = reviewerName; }
}
