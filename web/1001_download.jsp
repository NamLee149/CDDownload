<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>CD Download</title>
        <link rel="stylesheet" href="styles/main.css">
    </head>
    <body>
        <h1>Albums Nhạc EDM</h1>
        <table>
            <tr>
                <th>Tên nhạc </th>
                <th>Link tải</th>
            </tr>
<!--            <tr>
                <td>Fly Away</td>
                <td><a href="./music/1001_download/Fly_Away.mp3" download="Fly_Away.mp3">Bấm vào đây</a></td>
            </tr>-->
            <tr>
                <td>Back One Day</td>
                <td><a href="./music/1001_download/Back_One_Day.mp3" download="Back_One_Day.mp3">Bấm vào đây</a></td>
            </tr>
        </table>
        <form action="download" method="POST">
            <input type="hidden" name="action" value="viewAlbums">
            <input type="submit" class="btn-submit" value="Trở Lại Trang Chính">
        </form>
    </body>
</html>
