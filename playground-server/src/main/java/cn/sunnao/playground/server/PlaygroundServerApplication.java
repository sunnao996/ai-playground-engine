package cn.sunnao.playground.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 项目的启动类
 *
 * @author sunnao
 */
@SpringBootApplication(scanBasePackages = {"${playground.info.base-package}.server", "${playground.info.base-package}.module"})
public class PlaygroundServerApplication {

    public static void main(String[] args) {

        SpringApplication.run(PlaygroundServerApplication.class, args);

    }

}
