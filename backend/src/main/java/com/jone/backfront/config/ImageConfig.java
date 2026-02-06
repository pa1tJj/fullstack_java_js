package com.jone.backfront.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
//spring không cho phép truy cập file ngoài resource/static nên phải cấu hình thủ công
public class ImageConfig implements WebMvcConfigurer{

	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) { //hàm thêm trình xử lý tài nguyên để phục vụ các tài nguyên tĩnh
		registry.addResourceHandler("/images/**") //khi truy cập url được request thì Spring sẽ tìm file tương ứng
		        .addResourceLocations("file:images/");// file: chỉ định thư mục ngoài project, images: là file tự tạo
	}
}
/*
 class ResourceHandlerRegistry :
=>Lưu trữ thông tin đăng ký của các trình xử lý tài nguyên để phục vụ các tài nguyên tĩnh như hình ảnh, tệp CSS và các tài nguyên khác thông qua Spring MVC,
bao gồm cả việc thiết lập các tiêu đề bộ nhớ cache được tối ưu hóa để tải hiệu quả trong trình duyệt web. Tài nguyên có thể được phục vụ từ các vị trí nằm dưới
thư mục gốc của ứng dụng web, từ classpath và các vị trí khác.

=>Để tạo trình xử lý tài nguyên, hãy addResourceHandler(String...) cung cấp các mẫu đường dẫn URL mà trình xử lý cần được gọi để phục vụ các tài nguyên tĩnh 
(ví dụ: "/resources/**").

=>Sau đó, sử dụng các phương thức bổ sung trên đối tượng trả về ResourceHandlerRegistrationđể thêm một hoặc nhiều vị trí từ đó phục vụ nội dung tĩnh 
(ví dụ: { "/", "classpath:/META-INF/public-web-resources/"}) hoặc để chỉ định khoảng thời gian lưu vào bộ nhớ cache cho các tài nguyên được phục vụ.
*/