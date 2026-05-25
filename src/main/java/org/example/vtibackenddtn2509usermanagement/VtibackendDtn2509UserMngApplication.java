package org.example.vtibackenddtn2509usermanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableMethodSecurity
public class VtibackendDtn2509UserMngApplication
{
    //1. Có source code đầy đủ => đẩy lên 1 repo có sẵn
    //2. Kéo 1 repo mới về và thực hiện coding

    // main/master: Chứa code stable nhất - triển khai cho người dùng đầu cuối
    // staging/uat: Phục vụ cho việc nghiệm thu với khách hàng
    // develop/qc: Chứa các tính năng đang phát triển - dành cho dev test
    // feature: login, logout - do dev phát triển

    public static void main(String[] args)
    {
        SpringApplication.run(VtibackendDtn2509UserMngApplication.class, args);
    }

}
