<!DOCTYPE html>
<html>
<head>
    <title>My Java App</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        h1 { color: #333; }
        .container { max-width: 800px; margin: 0 auto; }
    </style>
</head>
<body>
    <div class="container">
        <h1>Welcome to CI/CD Pipeline Demo</h1>
        <p>This application is deployed automatically via Jenkins</p>
        <ul>
            <li><a href="hello">Test Servlet</a></li>
            <li>Build Date: <%= new java.util.Date() %></li>
        </ul>
    </div>
</body>
</html>
