<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>CD Download</title>
        <link rel="stylesheet" href="styles/main.css">
    </head>
    <body>
        <h1>Albums Nhạc Chill</h1>
        <table>
            <tr>
                <th>Tên nhạc </th>
                <th>Link tải</th>
            </tr>
<!--            <tr>
                <td>Usagi Flap</td>
                <td><a href="./music/1000_download/Usagi_Flap.mp3" download="Usagi_Flap.mp3">Bấm vào đây</a></td>
            </tr>-->
            <tr>
                <td>Target for love</td>
                <td><a href="./music/1000_download/Target_For_Love.mp3" download="Target_For_Love.mp3">Bấm vào đây</a></td>
            </tr>
        </table>
        <form action="download" method="POST">
            <input type="hidden" name="action" value="viewAlbums">
            <input type="submit" class="btn-submit" value="Trở Lại Trang Chính">
        </form>
    </body>
</html>
