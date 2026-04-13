package ra.edu.ex03.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInit extends AbstractAnnotationConfigDispatcherServletInitializer {

    @Override
    protected String[] getServletMappings() {
        return new String[0];
    }

    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        // Đường dẫn lưu file tạm (Thư mục này nên tồn tại trên server)
        String location = "C:/RikkeiFood_Temp/";
        // File tối đa 5MB (5 * 1024 * 1024 bytes)
        long maxFileSize = 5242880L;
        // Tổng request tối đa 10MB (10 * 1024 * 1024 bytes)
        long maxRequestSize = 10485760L;
        // Kích thước file ghi tạm ra ổ cứng
        int fileSizeThreshold = 0;

        MultipartConfigElement multipartConfigElement = new MultipartConfigElement(
                location, maxFileSize, maxRequestSize, fileSizeThreshold);

        registration.setMultipartConfig(multipartConfigElement);
    }

    @Override
    protected Class<?> @Nullable [] getRootConfigClasses() {
        return new Class[0];
    }

    @Override
    protected Class<?> @Nullable [] getServletConfigClasses() {
        return new Class[0];
    }
}
