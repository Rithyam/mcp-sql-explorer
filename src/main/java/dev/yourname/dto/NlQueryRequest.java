package dev.yourname.dto;

public class NlQueryRequest {
    private String question;

    public NlQueryRequest() {}

    public NlQueryRequest(String question) {
        this.question = question;
    }

    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }
}
