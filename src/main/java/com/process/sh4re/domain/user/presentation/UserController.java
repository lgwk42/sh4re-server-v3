package com.process.sh4re.domain.user.presentation;

import com.process.sh4re.domain.user.application.data.ChangeThemeData;
import com.process.sh4re.domain.user.application.data.GetMyProfileData;
import com.process.sh4re.domain.user.application.usecase.ChangeThemeUseCase;
import com.process.sh4re.domain.user.application.usecase.GetMyProfileUseCase;
import com.process.sh4re.domain.user.presentation.dto.ChangeThemeDto;
import com.process.sh4re.domain.user.presentation.dto.GetMyProfileDto;
import com.process.sh4re.domain.user.presentation.mapper.ChangeThemeMapper;
import com.process.sh4re.domain.user.presentation.mapper.GetMyProfileMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {
  private final ChangeThemeUseCase changeThemeUseCase;
  private final GetMyProfileUseCase getMyProfileUseCase;

  @PatchMapping("/theme")
  public ResponseEntity<ChangeThemeDto.Response> changeTheme(
      @Valid @RequestBody ChangeThemeDto.Request request
  ) {
    ChangeThemeData.Command command = request.toCommand(0L);
    ChangeThemeData.Result result = changeThemeUseCase.execute(command);

    return ResponseEntity.ok(ChangeThemeMapper.toResponse(result));
  }

  @GetMapping("/me")
  public ResponseEntity<GetMyProfileDto.Response> getMyProfile() {
    GetMyProfileData.Command command = new GetMyProfileData.Command(0L);
    GetMyProfileData.Result result = getMyProfileUseCase.execute(command);

    return ResponseEntity.ok(GetMyProfileMapper.toResponse(result));
  }
}
