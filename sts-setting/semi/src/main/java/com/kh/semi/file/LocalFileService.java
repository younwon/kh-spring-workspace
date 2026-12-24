package com.kh.semi.file;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.cert.Extension;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class LocalFileService implements FileService {
	
	private final Path fileLocation;
	
	public LocalFileService() {
		this.fileLocation = Paths.get("uploads").toAbsolutePath().normalize();
								// .get("경로") : 문자열 => 경로 객체로 반환
								// .toAbsolutePath : 실행위치 기준 전체 경로로 반환
								// .normalize : 경로 내부에 ., .. 정리
	}
	
	@Override
	public String store(MultipartFile file) {
		
		String originalFileName = file.getOriginalFilename();
		String ext = originalFileName.substring(originalFileName.lastIndexOf("."));
		
		String changeName = UUID.randomUUID() + ext; //랜덤한 이름 만들어주는
		Path targetLocation = this.fileLocation.resolve(changeName); // C://0930/sts/원본파일명 (MAC과 윈도우의 경로 문자 차이 때문)
		
		try {
			Files.copy(file.getInputStream(), // 어디서 : 업로드된 파일 내용
					   targetLocation,        // 어디로 : 저장할 위치
					   StandardCopyOption.REPLACE_EXISTING); // 똑같은 파일 올라오면 덮어쓰기 하는 옵션
			
			return "http://localhost:8000/uploads/" + changeName;
		} catch (IOException e) {
			e.printStackTrace();
			throw new RuntimeException("이상한 파일이다");
		}
		
	}

}
