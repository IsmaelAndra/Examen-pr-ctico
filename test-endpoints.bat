@echo off
REM ============================================
REM Script de prueba de endpoints
REM Requiere: curl instalado
REM Orden: 1) Eureka 2) Library 3) Users
REM ============================================

echo ========================================
echo 1. VERIFICAR EUREKA DASHBOARD
echo ========================================
curl -s http://localhost:8761/ | findstr "eureka" >nul && echo [OK] Eureka corriendo || echo [ERROR] Eureka no responde

echo.
echo ========================================
echo 2. LIBRARY - GET todos (paginado)
echo ========================================
curl -s http://localhost:8081/api/books?page=0&size=5
echo.

echo.
echo ========================================
echo 3. LIBRARY - GET by ID (id=1)
echo ========================================
curl -s http://localhost:8081/api/books/1
echo.

echo.
echo ========================================
echo 4. LIBRARY - GET search by title
echo ========================================
curl -s "http://localhost:8081/api/books/search/title?title=clean"
echo.

echo.
echo ========================================
echo 5. LIBRARY - GET search by author
echo ========================================
curl -s "http://localhost:8081/api/books/search/author?author=martin"
echo.

echo.
echo ========================================
echo 6. LIBRARY - POST crear libro
echo ========================================
curl -s -X POST http://localhost:8081/api/books -H "Content-Type: application/json" -d "{\"title\":\"Nuevo Libro\",\"author\":\"Nuevo Autor\",\"isbn\":\"9999999999999\",\"publishedDate\":\"2024-01-01\",\"genre\":\"Test\",\"available\":true}"
echo.

echo.
echo ========================================
echo 7. LIBRARY - PUT actualizar libro
echo ========================================
curl -s -X PUT http://localhost:8081/api/books/1 -H "Content-Type: application/json" -d "{\"title\":\"Clean Code Updated\",\"author\":\"Robert C. Martin\",\"isbn\":\"9780132350884\",\"publishedDate\":\"2008-08-01\",\"genre\":\"Programming\",\"available\":true}"
echo.

echo.
echo ========================================
echo 8. LIBRARY - PATCH disponibilidad
echo ========================================
curl -s -X PATCH http://localhost:8081/api/books/1/availability -H "Content-Type: application/json" -d "{\"available\":false}"
echo.

echo.
echo ========================================
echo 9. LIBRARY - DELETE libro
echo ========================================
curl -s -X DELETE http://localhost:8081/api/books/21 -w "HTTP Status: %{http_code}"
echo.

echo.
echo ========================================
echo 10. USERS - GET todos
echo ========================================
curl -s http://localhost:8082/api/users
echo.

echo.
echo ========================================
echo 11. USERS - GET by ID (id=1)
echo ========================================
curl -s http://localhost:8082/api/users/1
echo.

echo.
echo ========================================
echo 12. USERS - POST crear usuario
echo ========================================
curl -s -X POST http://localhost:8082/api/users -H "Content-Type: application/json" -d "{\"name\":\"Test User\",\"email\":\"test@email.com\",\"password\":\"123456\",\"role\":\"USER\"}"
echo.

echo.
echo ========================================
echo 13. VERIFICAR EUREKA DASHBOARD
echo ========================================
start http://localhost:8761

echo.
echo ========================================
echo PRUEBAS COMPLETADAS
echo ========================================
pause
