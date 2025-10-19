-- kreiranje baze podataka
DROP DATABASE IF EXISTS Zooloski_vrt;
CREATE DATABASE Zooloski_vrt;
USE Zooloski_vrt;

-- kreiranje tabela
DROP TABLE IF EXISTS Zivotinja;
CREATE TABLE Zivotinja
(
mbrZiv bigint,
imeZiv varchar(50),
gRod int,
gdol int,
pol varchar(50),
masZiv float,
brKart bigint,
datVak date,
idVrste bigint,
brKav bigint,
PRIMARY KEY (mbrZiv)
);

DROP TABLE IF EXISTS Vrsta;
CREATE TABLE Vrsta
(
idVrste bigint,
nazivVrste varchar(50),
porijeklo varchar(50),
prosjDob int,
prosjMasa int,
vrstaStan varchar(255),
vrstaHran varchar(255),
vrijemeRaz varchar(255),
PRIMARY KEY (idVrste)
);

DROP TABLE IF EXISTS Kavez;
CREATE TABLE Kavez
(
brKav bigint,
velKav bigint,
zasKav varchar(255),
brHranilica int,
stanKav varchar(255),
oznObl varchar(255),
PRIMARY KEY (brKav)
);

DROP TABLE IF EXISTS Oblast;
CREATE TABLE Oblast
(
oznObl varchar(255),
lokObl varchar(255),
stranaSv varchar(255),
udaljenostObl float,
povrObl float,
PRIMARY KEY (oznObl)
);

DROP TABLE IF EXISTS Predstava;
CREATE TABLE Predstava
(
idPred bigint,
nazPred varchar(50),
radnja varchar(500),
vrijemeTraj int,
PRIMARY KEY (idPred)
);

DROP TABLE IF EXISTS ProstorPredstave;
CREATE TABLE ProstorPredstave
(
oznProst varchar(50),
velProst float,
stanProst varchar(255),
oznObl varchar(255),
PRIMARY KEY (oznProst)
);

DROP TABLE IF EXISTS Izvedba;
CREATE TABLE Izvedba
(
idPred bigint,
oznProst varchar(50),
idIzvedbe bigint,
brojZiv int,
brojUposl int,
PRIMARY KEY (idPred, oznProst, idIzvedbe)
);

DROP TABLE IF EXISTS Uposlenik;
CREATE TABLE Uposlenik
(
mbrUp bigint,
jbmg bigint,
imeUp varchar(50),
prezUp varchar(50),
datRod date,
godZap int,
zvanje varchar(255),
postBr int,
sifRadMj bigint,
PRIMARY KEY (mbrUp)
);

DROP TABLE IF EXISTS RadnoMjesto;
CREATE TABLE RadnoMjesto
(
sifRadMj bigint,
nazivRadMj varchar(255),
zanimanje varchar(255),
brojIzv bigint,
PRIMARY KEY (sifRadMj)
);

DROP TABLE IF EXISTS Mjesto;
CREATE TABLE Mjesto
(
postBr int,
grad varchar(255),
kanton varchar(255),
drzava varchar(255),
PRIMARY KEY (postBr)
);

DROP TABLE IF EXISTS predstavlja;
CREATE TABLE predstavlja
(
idPred bigint,
mbrZiv bigint,
mbrUp bigint,
PRIMARY KEY (idPred, mbrZiv, mbrUp)
);

DROP TABLE IF EXISTS hrani;
CREATE TABLE hrani
(
mbrUp bigint,
idVrste bigint,
vrijemeHran time,
PRIMARY KEY (mbrUp, idVrste)
);

-- dodavanje stranih kljuceva
ALTER TABLE Zivotinja
ADD FOREIGN KEY (idVrste) REFERENCES Vrsta(idVrste);
ALTER TABLE Zivotinja
ADD FOREIGN KEY (brKav) REFERENCES Kavez(brKav);

ALTER TABLE Kavez
ADD FOREIGN KEY (oznObl) REFERENCES Oblast(oznObl);

ALTER TABLE ProstorPredstave
ADD FOREIGN KEY (oznObl) REFERENCES Oblast(oznObl);

ALTER TABLE Uposlenik
ADD FOREIGN KEY (postBr) REFERENCES Mjesto(postBr);
ALTER TABLE Uposlenik
ADD FOREIGN KEY (sifRadMj) REFERENCES RadnoMjesto(sifRadMj);


-- punjenje podataka
LOAD DATA INFILE 'C:/ProgramData/MySQL/MySQL Server 8.0/Uploads/hrani.csv'
INTO TABLE hrani
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS;

LOAD DATA INFILE 'C:/ProgramData/MySQL/MySQL Server 8.0/Uploads/vrsta.csv'
INTO TABLE Vrsta
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS;

LOAD DATA INFILE 'C:/ProgramData/MySQL/MySQL Server 8.0/Uploads/oblast.csv'
INTO TABLE Oblast
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS;

LOAD DATA INFILE 'C:/ProgramData/MySQL/MySQL Server 8.0/Uploads/predstava.csv'
INTO TABLE Predstava
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS;

LOAD DATA INFILE 'C:/ProgramData/MySQL/MySQL Server 8.0/Uploads/izvedba.csv'
INTO TABLE Izvedba
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS;

LOAD DATA INFILE 'C:/ProgramData/MySQL/MySQL Server 8.0/Uploads/radno_mjesto.csv'
INTO TABLE RadnoMjesto
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS;

LOAD DATA INFILE 'C:/ProgramData/MySQL/MySQL Server 8.0/Uploads/mjesto.csv'
INTO TABLE Mjesto
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS;

LOAD DATA INFILE 'C:/ProgramData/MySQL/MySQL Server 8.0/Uploads/predstavlja.csv'
INTO TABLE predstavlja
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS;

LOAD DATA INFILE 'C:/ProgramData/MySQL/MySQL Server 8.0/Uploads/prostor_predstave.csv'
INTO TABLE ProstorPredstave
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS;

LOAD DATA INFILE 'C:/ProgramData/MySQL/MySQL Server 8.0/Uploads/uposlenik.csv'
INTO TABLE Uposlenik
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS
(mbrUp,jbmg,imeUp,prezUp,@datRod,godZap,zvanje,postBr,sifRadMj)
SET datRod=str_to_date(@datRod,'%d-%m-%Y');

LOAD DATA INFILE 'C:/ProgramData/MySQL/MySQL Server 8.0/Uploads/kavez.csv'
INTO TABLE Kavez
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS;

LOAD DATA INFILE 'C:/ProgramData/MySQL/MySQL Server 8.0/Uploads/zivotinja.csv'
INTO TABLE Zivotinja
FIELDS TERMINATED BY ';'
LINES TERMINATED BY '\r\n'
IGNORE 1 ROWS
(mbrZiv,imeZiv,gRod,gdol,porodica,masZiv,brKart,@datVak,idVrste,brKav)
SET datVak=str_to_date(@datVak,'%d-%m-%Y');

SELECT * FROM Zivotinja;