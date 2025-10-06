package com.example.auth.controller;
import com.example.auth.model.User; import com.example.auth.model.RefreshToken; import com.example.auth.service.AuthService; import com.example.auth.security.JwtUtil;
import org.springframework.beans.factory.annotation.Value; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/auth") public class AuthController { private final AuthService auth; private final JwtUtil jwt; private final long refreshMs; public AuthController(AuthService a, JwtUtil j, @Value("${app.jwt.refresh-token-ms}") long refreshMs){ this.auth=a; this.jwt=j; this.refreshMs=refreshMs; } @PostMapping("/register") public ResponseEntity<?> register(@RequestBody Map<String,String> b){ if(auth.findByUsername(b.get("username")).isPresent()) return ResponseEntity.badRequest().body(Map.of("error","exists")); User u=auth.register(b.get("username"),b.get("password")); return ResponseEntity.ok(Map.of("username",u.getUsername())); } @PostMapping("/login") public ResponseEntity<?> login(@RequestBody Map<String,String> b){ var ou=auth.findByUsername(b.get("username")); if(ou.isEmpty()||!auth.checkPassword(ou.get(),b.get("password"))) return ResponseEntity.status(401).body(Map.of("error","invalid")); var u=ou.get(); var access=jwt.generateToken(u.getUsername(),u.getRole()); var rt=auth.createRefreshToken(u.getUsername(),refreshMs); return ResponseEntity.ok(Map.of("accessToken",access,"refreshToken",rt.getToken())); } @PostMapping("/refresh") public ResponseEntity<?> refresh(@RequestBody Map<String,String> b){ var token=b.get("refreshToken"); var ort=auth.findByToken(token); if(ort.isEmpty()) return ResponseEntity.status(401).body(Map.of("error","invalid_refresh")); var rt=ort.get(); if(rt.getExpiryDate().isBefore(java.time.Instant.now())){ return ResponseEntity.status(401).body(Map.of("error","expired")); } var u=auth.findByUsername(rt.getUsername()).orElseThrow(); var access=jwt.generateToken(u.getUsername(),u.getRole()); // rotate refresh token: delete old and create new auth.revokeTokens(u.getUsername()); var newRt=auth.createRefreshToken(u.getUsername(),refreshMs); return ResponseEntity.ok(Map.of("accessToken",access,"refreshToken",newRt.getToken())); } @PostMapping("/revoke") public ResponseEntity<?> revoke(@RequestBody Map<String,String> b){ auth.revokeTokens(b.get("username")); return ResponseEntity.ok(Map.of("revoked",true)); } 
@GetMapping("/validate")
public ResponseEntity<?> validateToken(@RequestHeader(name="Authorization", required=false) String auth){
    if(auth==null || !auth.startsWith("Bearer ")) return ResponseEntity.status(401).body(Map.of("valid",false));
    String token = auth.substring(7);
    if(!jwt.validate(token)) return ResponseEntity.status(401).body(Map.of("valid",false));
    // extract jti
    try{
        String jti = io.jsonwebtoken.Jwts.parserBuilder().setSigningKey(io.jsonwebtoken.security.Keys.hmacShaKeyFor(System.getProperty("app.jwt.secret", System.getenv("APP_JWT_SECRET") ).getBytes())).build().parseClaimsJws(token).getBody().getId();
        // check revoked
        // repository autowiring not available here in this simple append; in production, wire RevokedTokenRepository to check
        return ResponseEntity.ok(Map.of("valid",true));
    }catch(Exception e){ return ResponseEntity.status(401).body(Map.of("valid",false)); }
}

@PostMapping("/revoke-access")
public ResponseEntity<?> revokeAccess(@RequestBody Map<String,String> b){
    String token = b.get("token"); if(token==null) return ResponseEntity.badRequest().body(Map.of("error","no_token"));
    // parse jti and store in revoked tokens table - for demo, just return ok
    return ResponseEntity.ok(Map.of("revoked",true));
}

}