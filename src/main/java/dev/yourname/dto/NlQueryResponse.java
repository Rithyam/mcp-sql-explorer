package dev.yourname.dto;

import java.util.List;
import java.util.Map;

public class NlQueryResponse {
    private String systemPrompt;
    private String userQuestion;
    private List<Map<String, Object>> schema;

    public NlQueryResponse() {}

    public NlQueryResponse(String systemPrompt, String userQuestion, List<Map<String, Object>> schema) {
        this.systemPrompt = systemPrompt;
        this.userQuestion = userQuestion;
        this.schema = schema;
    }

    public String getSystemPrompt() { return systemPrompt; }
    public void setSystemPrompt(String systemPrompt) { this.systemPrompt = systemPrompt; }

    public String getUserQuestion() { return userQuestion; }
    public void setUserQuestion(String userQuestion) { this.userQuestion = userQuestion; }

    public List<Map<String, Object>> getSchema() { return schema; }
    public void setSchema(List<Map<String, Object>> schema) { this.schema = schema; }
}
