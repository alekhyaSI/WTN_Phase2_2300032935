package com.banking.authservice;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import javax.crypto.SecretKey;
import java.util.Date;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final UserRepository repo; private final BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
 public AuthController(UserRepository repo){this.repo=repo;}
 private SecretKey key(){String s=System.getenv("JWT_SECRET"); if(s==null||s.isBlank()) throw new IllegalStateException("Set JWT_SECRET environment variable"); return Keys.hmacShaKeyFor(java.util.Base64.getDecoder().decode(s.replaceAll("\\s+","")));}
 @PostMapping("/register") @ResponseStatus(HttpStatus.CREATED) public Map<String,Object> register(@RequestBody RegisterRequest r){if(r.email()==null||!r.email().contains("@")||r.password()==null||r.password().length()<8) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Valid email and password (8+ chars) required"); if(repo.existsByEmail(r.email())) throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already registered"); User u=new User();u.email=r.email().toLowerCase();u.passwordHash=encoder.encode(r.password());u.role="CUSTOMER";repo.save(u);return Map.of("message","Registration successful","userId",u.id,"role",u.role);}
 @PostMapping("/login") public Map<String,Object> login(@RequestBody RegisterRequest r){User u=repo.findByEmail(r.email().toLowerCase()).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid credentials"));if(!encoder.matches(r.password(),u.passwordHash))throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid credentials");String token=Jwts.builder().subject(u.id.toString()).claim("userId",u.id).claim("role",u.role).issuedAt(new Date()).expiration(new Date(System.currentTimeMillis()+1800000)).signWith(key()).compact();return Map.of("token",token,"tokenType","Bearer","expiresIn",1800,"userId",u.id,"role",u.role);}
}
record RegisterRequest(String email,String password){}
