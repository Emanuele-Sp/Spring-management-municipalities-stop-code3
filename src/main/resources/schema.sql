SET MODE MySQL;

-- --------------------------------------------------------
-- Struttura della tabella `coordinate`
-- --------------------------------------------------------

CREATE TABLE IF NOT EXISTS coordinate (
    id INT AUTO_INCREMENT PRIMARY KEY,
    lat DOUBLE NOT NULL,
    lng DOUBLE NOT NULL
);

-- --------------------------------------------------------
-- Dump dei dati per la tabella `coordinate`
-- --------------------------------------------------------

INSERT INTO coordinate (`lat`, `lng`) VALUES
(41.8930549621582, 12.48277759552002),
(45.46694564819336, 9.1899995803833),
(40.83333206176758, 14.25);

-- --------------------------------------------------------
-- Struttura della tabella `comuni`
-- --------------------------------------------------------

CREATE TABLE IF NOT EXISTS comuni (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    codice_catastale VARCHAR(4) NOT NULL,
    provincia VARCHAR(10) NOT NULL,
    cap VARCHAR(5) NOT NULL,
    prefisso VARCHAR(4) NOT NULL,
    mail VARCHAR(255) NOT NULL,
    pec VARCHAR(255) NOT NULL,
    telefono VARCHAR(30) NOT NULL,
    fax VARCHAR(30) NOT NULL,
    id_coordinata INT NOT NULL,
    FOREIGN KEY (id_coordinata) REFERENCES coordinate(id) ON DELETE CASCADE ON UPDATE CASCADE
);

-- --------------------------------------------------------
-- Dump dei dati per la tabella `comuni`
-- --------------------------------------------------------

INSERT INTO comuni (`nome`, `codice_catastale`, `provincia`, `cap`, `prefisso`, `mail`, `pec`, `telefono`, `fax`, `id_coordinata`) VALUES
('Roma', 'H501', '058', '00186', '06', 'ld.gabinetto@comune.roma.it', 'protocollo.segretariato@pec.comune.roma.it', '+39 06/67102001', '+39 06/67103590', 1),
('Milano', 'F205', '015', '20141', '02', 'stl.informagiovani@comune.milano.it', 'protocollo@postacert.comune.milano.it', '+39 02 0202', '+39 02 88452170', 2),
('Napoli', 'F839', '063', '80127', '081', 'sindaco@comune.napoli.it', 'protocollo@pec.comune.napoli.it', '+39 081 7951111', '+39 081 7955509', 3);