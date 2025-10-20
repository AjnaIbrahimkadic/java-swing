use Zooloski_vrt;

-- kreiranje tabela
DROP TABLE IF EXISTS Zivotinja;
CREATE TABLE Zivotinja
(
    mbrZiv  bigint auto_increment primary KEY,
    imeZiv  varchar(50),
    gRod    int,
    gdol    int,
    pol     varchar(50),
    masZiv  float,
    brKart  bigint,
    datVak  date,
    idVrste bigint,
    brKav   bigint
);

DROP TABLE IF EXISTS Vrsta;
CREATE TABLE Vrsta
(
    idVrste    bigint AUTO_INCREMENT primary KEY,
    nazivVrste varchar(50),
    porijeklo  varchar(50),
    prosjDob   int,
    prosjMasa  int,
    vrstaStan  varchar(255),
    vrstaHran  varchar(255),
    vrijemeRaz varchar(255)
);

DROP TABLE IF EXISTS Kavez;
CREATE TABLE Kavez
(
    brKav       bigint primary key auto_increment,
    velKav      bigint,
    zasKav      varchar(255),
    brHranilica int,
    stanKav     varchar(255),
    oznObl      varchar(255)
);

DROP TABLE IF EXISTS Oblast;
CREATE TABLE Oblast
(
    oznObl        varchar(255),
    lokObl        varchar(255),
    stranaSv      varchar(255),
    udaljenostObl float,
    povrObl       float,
    PRIMARY KEY (oznObl)
);

DROP TABLE IF EXISTS Predstava;
CREATE TABLE Predstava
(
    idPred      bigint primary key auto_increment,
    nazPred     varchar(50),
    radnja      varchar(500),
    vrijemeTraj int
);

DROP TABLE IF EXISTS ProstorPredstave;
CREATE TABLE ProstorPredstave
(
    oznProst  varchar(50),
    velProst  float,
    stanProst varchar(255),
    oznObl    varchar(255),
    PRIMARY KEY (oznProst)
);

DROP TABLE IF EXISTS Izvedba;
CREATE TABLE Izvedba
(
    idPred    bigint,
    oznProst  varchar(50),
    idIzvedbe bigint,
    brojZiv   int,
    brojUposl int,
    PRIMARY KEY (idPred, oznProst, idIzvedbe)
);

DROP TABLE IF EXISTS Uposlenik;
CREATE TABLE Uposlenik
(
    mbrUp    bigint primary key auto_increment,
    jbmg     bigint,
    imeUp    varchar(50),
    prezUp   varchar(50),
    datRod   date,
    godZap   int,
    zvanje   varchar(255),
    postBr   int,
    sifRadMj bigint
);

DROP TABLE IF EXISTS RadnoMjesto;
CREATE TABLE RadnoMjesto
(
    sifRadMj   bigint primary key auto_increment,
    nazivRadMj varchar(255),
    zanimanje  varchar(255),
    brojIzv    bigint
);

DROP TABLE IF EXISTS Mjesto;
CREATE TABLE Mjesto
(
    postBr int primary key auto_increment,
    grad   varchar(255),
    kanton varchar(255),
    drzava varchar(255)
);

DROP TABLE IF EXISTS Predstavlja;
CREATE TABLE Predstavlja
(
    idPred bigint,
    mbrZiv bigint,
    mbrUp  bigint,
    PRIMARY KEY (idPred, mbrZiv, mbrUp)
);

DROP TABLE IF EXISTS Hrani;
CREATE TABLE Hrani
(
    mbrUp       bigint,
    idVrste     bigint,
    vrijemeHran time,
    PRIMARY KEY (mbrUp, idVrste)
);

-- dodavanje stranih kljuceva
ALTER TABLE Zivotinja
    ADD FOREIGN KEY (idVrste) REFERENCES Vrsta (idVrste);
ALTER TABLE Zivotinja
    ADD FOREIGN KEY (brKav) REFERENCES Kavez (brKav);

ALTER TABLE Kavez
    ADD FOREIGN KEY (oznObl) REFERENCES Oblast (oznObl);

ALTER TABLE ProstorPredstave
    ADD FOREIGN KEY (oznObl) REFERENCES Oblast (oznObl);

ALTER TABLE Uposlenik
    ADD FOREIGN KEY (postBr) REFERENCES Mjesto (postBr);
ALTER TABLE Uposlenik
    ADD FOREIGN KEY (sifRadMj) REFERENCES RadnoMjesto (sifRadMj);


-- punjenje podataka
INSERT INTO Vrsta (idVrste, nazivVrste, porijeklo, prosjDob, prosjMasa, vrstaStan, vrstaHran, vrijemeRaz)
VALUES (1, 'Lav', 'Afrika', 14, 225, 'Savana', 'Mesojedi', 'Juli');
INSERT INTO Vrsta (idVrste, nazivVrste, porijeklo, prosjDob, prosjMasa, vrstaStan, vrstaHran, vrijemeRaz)
VALUES (2, 'Zebra', 'Afrika', 30, 294, 'Stepe', 'Biljojedi', 'Maj');
INSERT INTO Vrsta (idVrste, nazivVrste, porijeklo, prosjDob, prosjMasa, vrstaStan, vrstaHran, vrijemeRaz)
VALUES (3, 'Zec', 'Europa', 12, 4, 'Livada', 'Biljojedi', 'Mart');
INSERT INTO Vrsta (idVrste, nazivVrste, porijeklo, prosjDob, prosjMasa, vrstaStan, vrstaHran, vrijemeRaz)
VALUES (4, 'Zirafa', 'Afrika', 25, 900, 'Savana', 'Biljojedi', 'August');
INSERT INTO Vrsta (idVrste, nazivVrste, porijeklo, prosjDob, prosjMasa, vrstaStan, vrstaHran, vrijemeRaz)
VALUES (5, 'Jelen', 'Euroazija', 13, 700, 'Suma', 'Biljojedi', 'Mart');

INSERT INTO Oblast (oznObl, lokObl, stranaSv, udaljenostObl, povrObl)
VALUES ('o1', 'sredina', 'jug', 500, 500);
INSERT INTO Oblast (oznObl, lokObl, stranaSv, udaljenostObl, povrObl)
VALUES ('o2', 'ulaz', 'sjever', 2, 350);
INSERT INTO Oblast (oznObl, lokObl, stranaSv, udaljenostObl, povrObl)
VALUES ('o3', 'izlaz', 'sjever', 1500, 600);
INSERT INTO Oblast (oznObl, lokObl, stranaSv, udaljenostObl, povrObl)
VALUES ('o4', 'sredina', 'istok', 300, 150);
INSERT INTO Oblast (oznObl, lokObl, stranaSv, udaljenostObl, povrObl)
VALUES ('o5', 'ulaz', 'zapad', 100, 100);

INSERT INTO Predstava (idPred, nazPred, radnja, vrijemeTraj)
VALUES (11, 'Lavlji krug', 'Prolaz lava kroz obruc', 20);
INSERT INTO Predstava (idPred, nazPred, radnja, vrijemeTraj)
VALUES (12, 'Trka', 'Utrka zeceva', 10);
INSERT INTO Predstava (idPred, nazPred, radnja, vrijemeTraj)
VALUES (13, 'Borba', 'Borba lavova', 15);
INSERT INTO Predstava (idPred, nazPred, radnja, vrijemeTraj)
VALUES (14, 'Vodopad', 'Zebra pije vodu', 15);
INSERT INTO Predstava (idPred, nazPred, radnja, vrijemeTraj)
VALUES (15, 'Tobogan', 'Zirafa spuste predmete niz vrat', 10);

INSERT INTO Kavez (brKav, velKav, zasKav, brHranilica, stanKav, oznObl)
VALUES (300, 70, 'struja', 3, 'Savana', 'o1');
INSERT INTO Kavez (brKav, velKav, zasKav, brHranilica, stanKav, oznObl)
VALUES (301, 10, 'zica', 10, 'Livada', 'o3');
INSERT INTO Kavez (brKav, velKav, zasKav, brHranilica, stanKav, oznObl)
VALUES (302, 50, 'struja', 2, 'Savana', 'o1');
INSERT INTO Kavez (brKav, velKav, zasKav, brHranilica, stanKav, oznObl)
VALUES (303, 45, 'ograda', 2, 'Stepa', 'o2');
INSERT INTO Kavez (brKav, velKav, zasKav, brHranilica, stanKav, oznObl)
VALUES (304, 60, 'Vograda', 3, 'Savana', 'o5');
INSERT INTO Kavez (brKav, velKav, zasKav, brHranilica, stanKav, oznObl)
VALUES (305, 40, 'zica', 1, 'Suma', 'o4');
INSERT INTO Kavez (brKav, velKav, zasKav, brHranilica, stanKav, oznObl)
VALUES (306, 20, 'staklo', 2, 'Livada', 'o4');

INSERT INTO Izvedba (idPred, oznProst, idIzvedbe, brojZiv, brojUposl)
VALUES (11, 21, 41, 2, 3);
INSERT INTO Izvedba (idPred, oznProst, idIzvedbe, brojZiv, brojUposl)
VALUES (12, 22, 42, 5, 2);
INSERT INTO Izvedba (idPred, oznProst, idIzvedbe, brojZiv, brojUposl)
VALUES (13, 23, 43, 2, 2);
INSERT INTO Izvedba (idPred, oznProst, idIzvedbe, brojZiv, brojUposl)
VALUES (14, 21, 44, 1, 1);
INSERT INTO Izvedba (idPred, oznProst, idIzvedbe, brojZiv, brojUposl)
VALUES (15, 24, 45, 2, 2);

INSERT INTO RadnoMjesto (sifRadMj, nazivRadMj, zanimanje, brojIzv)
VALUES (111, 'Ljekar', 'veterinar', 5);
INSERT INTO RadnoMjesto (sifRadMj, nazivRadMj, zanimanje, brojIzv)
VALUES (112, 'Dreser', 'veterinar', 10);
INSERT INTO RadnoMjesto (sifRadMj, nazivRadMj, zanimanje, brojIzv)
VALUES (113, 'Pomoćni poslovi', 'građevinar', 5);
INSERT INTO RadnoMjesto (sifRadMj, nazivRadMj, zanimanje, brojIzv)
VALUES (114, 'Turistički vodič', 'Vodič', 15);
INSERT INTO RadnoMjesto (sifRadMj, nazivRadMj, zanimanje, brojIzv)
VALUES (115, 'Održavanje čistoće', 'sss', 10);

INSERT INTO Mjesto (postBr, grad, kanton, drzava)
VALUES (71000, 'Sarajevo', 'Sarajevski', 'BiH');
INSERT INTO Mjesto (postBr, grad, kanton, drzava)
VALUES (72000, 'Zenica', 'Ze-Do', 'BiH');
INSERT INTO Mjesto (postBr, grad, kanton, drzava)
VALUES (74250, 'Maglaj', 'Ze-Do', 'BiH');
INSERT INTO Mjesto (postBr, grad, kanton, drzava)
VALUES (75000, 'Tuzla', 'Tuzlanski', 'BiH');
INSERT INTO Mjesto (postBr, grad, kanton, drzava)
VALUES (10000, 'Zagreb', 'Zagrebačka', 'Hr');
INSERT INTO Mjesto (postBr, grad, kanton, drzava)
VALUES (74260, 'Tešanj', 'Ze-DO', 'BiH');
INSERT INTO Mjesto (postBr, grad, kanton, drzava)
VALUES (75276, 'Gračanica', 'Tuzlanski', 'BiH');
INSERT INTO Mjesto (postBr, grad, kanton, drzava)
VALUES (76250, 'Gradačac', 'Tuzlanski', 'BiH');

INSERT INTO Predstavlja (idPred, mbrZiv, mbrUp)
VALUES (11, 1, 11111);
INSERT INTO Predstavlja (idPred, mbrZiv, mbrUp)
VALUES (11, 1, 11112);
INSERT INTO Predstavlja (idPred, mbrZiv, mbrUp)
VALUES (11, 1, 11115);
INSERT INTO Predstavlja (idPred, mbrZiv, mbrUp)
VALUES (12, 2, 11111);
INSERT INTO Predstavlja (idPred, mbrZiv, mbrUp)
VALUES (12, 9, 11120);
INSERT INTO Predstavlja (idPred, mbrZiv, mbrUp)
VALUES (13, 1, 11120);
INSERT INTO Predstavlja (idPred, mbrZiv, mbrUp)
VALUES (13, 4, 11115);
INSERT INTO Predstavlja (idPred, mbrZiv, mbrUp)
VALUES (14, 5, 11119);
INSERT INTO Predstavlja (idPred, mbrZiv, mbrUp)
VALUES (15, 7, 11118);
INSERT INTO Predstavlja (idPred, mbrZiv, mbrUp)
VALUES (15, 8, 11117);

INSERT INTO ProstorPredstave (oznProst, velProst, stanProst, oznObl)
VALUES (21, 20, 'savana', 'o1');
INSERT INTO ProstorPredstave (oznProst, velProst, stanProst, oznObl)
VALUES (22, 30, 'livada', 'o1');
INSERT INTO ProstorPredstave (oznProst, velProst, stanProst, oznObl)
VALUES (23, 50, 'suma', 'o3');
INSERT INTO ProstorPredstave (oznProst, velProst, stanProst, oznObl)
VALUES (24, 35, 'stepa', 'o4');
INSERT INTO ProstorPredstave (oznProst, velProst, stanProst, oznObl)
VALUES (25, 40, 'suma', 'o2');

INSERT INTO Uposlenik (mbrUp, jbmg, imeUp, prezUp, datRod, godZap, zvanje, postBr, sifRadMj)
VALUES (11111, '2.80598E+12', 'Nikola', 'Bilič', '1975-05-28', 2013, 'veterinar', 71000, 111);
INSERT INTO Uposlenik (mbrUp, jbmg, imeUp, prezUp, datRod, godZap, zvanje, postBr, sifRadMj)
VALUES (11112, '1.20298E+12', 'Marija', 'Milič', '1980-02-12', 2019, 'veterinar', 75000, 112);
INSERT INTO Uposlenik (mbrUp, jbmg, imeUp, prezUp, datRod, godZap, zvanje, postBr, sifRadMj)
VALUES (11113, '3.0012E+13', 'Emir', 'Halilović', '1985-01-30', 2015, 'električar', 72000, 113);
INSERT INTO Uposlenik (mbrUp, jbmg, imeUp, prezUp, datRod, godZap, zvanje, postBr, sifRadMj)
VALUES (11114, '2.50699E+12', 'Amina', 'Bajrič', '1990-06-25', 2016, 'vodič', 74250, 114);
INSERT INTO Uposlenik (mbrUp, jbmg, imeUp, prezUp, datRod, godZap, zvanje, postBr, sifRadMj)
VALUES (11115, '2.50199E+12', 'Anto', 'Kovač', '1991-01-25', 2017, 'biolog', 71000, 114);
INSERT INTO Uposlenik (mbrUp, jbmg, imeUp, prezUp, datRod, godZap, zvanje, postBr, sifRadMj)
VALUES (11116, '6.062E+12', 'Aida', 'Ibišević', '1995-06-06', 2019, 'veterinar', 75000, 111);
INSERT INTO Uposlenik (mbrUp, jbmg, imeUp, prezUp, datRod, godZap, zvanje, postBr, sifRadMj)
VALUES (11117, '3.00498E+12', 'Ana', 'Pranjič', '1976-04-30', 2008, 'dreser', 71000, 111);
INSERT INTO Uposlenik (mbrUp, jbmg, imeUp, prezUp, datRod, godZap, zvanje, postBr, sifRadMj)
VALUES (11118, '3.03198E+12', 'Ahmed', 'Bošnjak', '1983-03-03', 2007, 'medicinar', 75000, 111);
INSERT INTO Uposlenik (mbrUp, jbmg, imeUp, prezUp, datRod, godZap, zvanje, postBr, sifRadMj)
VALUES (11119, '5.052E+13', 'Merima', 'Terzić', '1995-05-05', 2019, 'veterinar', 72000, 114);
INSERT INTO Uposlenik (mbrUp, jbmg, imeUp, prezUp, datRod, godZap, zvanje, postBr, sifRadMj)
VALUES (11120, '1.90499E+12', 'Tarik', 'Kovač', '1989-04-19', 2016, 'dreser', 71000, 112);

INSERT INTO Hrani (mbrUp, idVrste, vrijemeHran)
VALUES (11111, 1, 10),
       (11111, 2, 12),
       (11113, 2, 18),
       (11119, 3, 15),
       (11120, 4, 12),
       (11111, 4, 20),
       (11118, 5, 15);

INSERT INTO Zivotinja (mbrZiv, imeZiv, gRod, gdol, pol, masZiv, brKart, datVak, idVrste, brKav)
VALUES (1, 'Mila', 2010, 2010, 'female', 150, 10000, '2010-12-10', 1, 300),
       (2, 'Teo', 2010, 2010, 'male', 7, 10001, '2012-01-15', 3, 301),
       (3, 'Bobi', 2010, 2010, 'male', 250, 10002, '2011-01-31', 1, 300),
       (4, 'Alex', 2010, 2010, 'male', 270, 10003, '2016-02-02', 1, 302),
       (5, 'Murphy', 2010, 2010, 'male', 300, 10004, '2016-05-03', 2, 303),
       (6, 'Gloria', 2010, 2010, 'female', 310, 10005, '2017-05-05', 2, 303),
       (7, 'Melman', 2010, 2010, 'male', 900, 10006, '2018-12-16', 4, 304),
       (8, 'Bela', 2010, 2010, 'female', 890, 10007, '2019-05-12', 4, 304),
       (9, 'Tobi', 2010, 2010, 'male', 5, 10008, '2015-05-13', 3, 301),
       (10, 'Lea', 2010, 2010, 'female', 4, 10008, '2015-05-13', 3, 303);

SELECT *
FROM Zivotinja;