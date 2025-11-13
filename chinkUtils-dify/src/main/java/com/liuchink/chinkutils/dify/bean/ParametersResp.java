package com.liuchink.chinkutils.dify.bean;

import com.alibaba.fastjson2.annotation.JSONField;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.List;
import java.util.Map;

/**
 * @author wangluo
 * @since 2024/8/2 7:21
 */
@EqualsAndHashCode(callSuper = true)
@Data
@ToString(callSuper = true)
public class ParametersResp extends DifyBaseResp {
    @JSONField(name = "opening_statement")
    private String openingStatement;
    @JSONField(name = "suggested_questions")
    private List<String> suggestedQuestions;
    @JSONField(name = "suggested_questions_after_answer")
    private ParametersSuggestedQuestionsAfterAnswerResp suggestedQuestionsAfterAnswer;
    @JSONField(name = "speech_to_text")
    private ParametersSpeechToTextResp speechToText;
    @JSONField(name = "text_to_speech")
    private ParametersTextToSpeechResp textToSpeech;
    @JSONField(name = "retriever_resource")
    private ParametersRetrieverResourceResp retrieverResource;
    @JSONField(name = "annotation_reply")
    private ParametersAnnotationReplyResp annotationReply;
    @JSONField(name = "user_input_form")
    private List<Map<String, ParametersFormElementResp>> userInputForm;
    @JSONField(name = "file_upload")
    private ParametersFileUploadResp fileUpload;
    @JSONField(name = "system_parameters")
    private ParametersSystemParametersResp systemParameters;
}
