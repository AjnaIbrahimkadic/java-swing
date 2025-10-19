LOAD DATA INFILE '/var/lib/mysql-files/mjesto.csv'
INTO TABLE Mjesto
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS;

LOAD DATA INFILE '/var/lib/mysql-files/predstavlja.csv'
INTO TABLE predstavlja
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS;

LOAD DATA INFILE '/var/lib/mysql-files/prostor_predstave.csv'
INTO TABLE ProstorPredstave
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS;

LOAD DATA INFILE '/var/lib/mysql-files/uposlenik.csv'
INTO TABLE Uposlenik
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS
(mbrUp,jbmg,imeUp,prezUp,@datRod,godZap,zvanje,postBr,sifRadMj)
SET datRod=str_to_date(@datRod,'%d-%m-%Y');

LOAD DATA INFILE '/var/lib/mysql-files/kavez.csv'
INTO TABLE Kavez
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS;

LOAD DATA INFILE '/var/lib/mysql-files/zivotinja.csv'
INTO TABLE Zivotinja
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS
(mbrZiv,imeZiv,gRod,gdol,porodica,masZiv,brKart,@datVak,idVrste,brKav)
SET datVak=str_to_date(@datVak,'%d-%m-%Y');

SELECT * FROM Zivotinja;