//package com.nhnacademy.securityexerise.config;
//
//import com.nhnacademy.securityexerise.model.ClassType;
//import com.nhnacademy.securityexerise.model.Member;
//import java.io.BufferedReader;
//import java.io.IOException;
//import java.io.InputStreamReader;
//import java.io.OutputStreamWriter;
//import java.io.Writer;
//import java.nio.charset.StandardCharsets;
//import org.springframework.http.HttpInputMessage;
//import org.springframework.http.HttpOutputMessage;
//import org.springframework.http.MediaType;
//import org.springframework.http.converter.AbstractHttpMessageConverter;
//import org.springframework.http.converter.HttpMessageNotReadableException;
//import org.springframework.http.converter.HttpMessageNotWritableException;
//
//public class CsvHttpMessageConverter extends AbstractHttpMessageConverter<Member> {
//
//    public CsvHttpMessageConverter() {
//        super(new MediaType("text", "csv"));
//    }
//
//    @Override
//    protected boolean supports(Class<?> clazz) {
//        return Member.class.isAssignableFrom(clazz);
//    }
//
//    @Override
//    protected Member readInternal(Class<? extends Member> clazz, HttpInputMessage inputMessage) throws IOException, HttpMessageNotReadableException {
//        //TODO Not Supported Type
//        try (BufferedReader br = new BufferedReader(new InputStreamReader(inputMessage.getBody(), StandardCharsets.UTF_8))){
//            String line = br.readLine();
//            if(line == null || line.isEmpty()) {
//                throw new HttpMessageNotReadableException("csv data is null", inputMessage);
//            }
//
//            String[] parts = line.split(",");
//            if(parts.length < 3) {
//                throw new HttpMessageNotReadableException("형식 올바르지 않음", inputMessage);
//            }
//            String name = parts[0].trim();
//            int age = Integer.parseInt(parts[1].trim());
//            ClassType type = ClassType.valueOf(parts[2].trim());
//
//            return new Member(name, age, type);
//        }
//    }
//
//    @Override
//    protected boolean canRead(MediaType mediaType) {
//        return false;
//    }
//
//    @Override
//    protected void writeInternal(Member member
//            , HttpOutputMessage outputMessage)
//            throws IOException, HttpMessageNotWritableException {
//
//        outputMessage.getHeaders().setContentType(MediaType.valueOf("text/csv; charset=UTF-8"));
//        try (Writer writer = new OutputStreamWriter(outputMessage.getBody())) {
//            //TODO
//            writer.write("id,name,age,clazz,role,\n");
//            String csv = String.format("%s,%d,%s", member.getName(), member.getAge(), member.getClazz().toString());
//            writer.write(csv);
//        }
//    }
//
//
//}