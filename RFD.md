    功能測試與測試資訊：此部分介紹了網站的主要功能，並提供測試連結和相關的API資訊。

    公告管理與設定：這部分講解了網站的公告相關設定，包含公告內容、圖片以及API調用方式。

    類別設定：此設定用於管理網站內容的分類。

    等級設定：這部分介紹了用戶或內容的等級設定。

功能與測試資訊

    網站連結：

        主要測試連結為：https://angular.schoolsoft.com.tw/login.do?method=agency&username=anid586

        資料連結為：https://angular.schoolsoft.com.tw/tp/tabselect/tabselect.jsp?tachno=014601

公告管理與頁面設定

這裡主要介紹公告管理的各項設定。

    API

        代碼：announce2002#004

        HTTP：GET

        路徑/參數：/v/4/announce2/u/4/announce2002/r/form2

        回傳：{"tempOpen": "1", "tempShowName": "1", "tempShowTitle": "1", "tempPage": "1"}

        相關資料表：SCHOOL.TEXT

        描述：select TEXT_TITLE, TEXT_CONTENT from S8146#1.TEXT where TEXT_TITLE like '%tempr%'

    公告管理下查詢部門

        代碼：announce2002#005

        HTTP：GET

        路徑/參數：/v/4/announce2/u/4/announce2002/r/form2_body18_u1dept

        回傳：{"": ""}

        相關資料表：SCHOOL.SCHDEPT

        描述：select dept_id, dept_name from S8146#1.SCHDEPT where status = '1'

    儲存部門

        代碼：announce2002#017

        HTTP：POST

        路徑/參數：/v/4/announce2/u/4/announce2002/r/form2_body2_radioTempopen

        回傳：{"success": "1"}

        相關資料表：SCHOOL.TEXT

        描述：update S8146#1.TEXT SET TEXT_CONTENT = '1' where TEXT_TITLE = 'tempopn_open'

    儲存使用者名稱

        代碼：announce2002#018

        HTTP：POST

        路徑/參數：/v/4/announce2/u/4/announce2002/r/form2_body2_radioTempopen

        回傳：{"success": "1"}

        相關資料表：SCHOOL.TEXT

        描述：update S8146#1.TEXT SET TEXT_CONTENT = '1' where TEXT_TITLE = 'tempopn_showName'

類別設定與等級設定

影片的最後部分簡要展示了這兩個功能，但並未提供詳細的API資訊。

    類別設定：頁面顯示了一個表格，其中包含 ID、中文名稱、英文名稱、群組代碼 等欄位，以及用於新增、編輯、刪除和查詢的按鈕。

    等級設定：此頁面同樣顯示了一個表格，其中包含等級設定的相關資訊，並配有操作按鈕。

