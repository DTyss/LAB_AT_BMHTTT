-- LAB 5: Ham bam - Chung chi so - BCrypt. Chay trong SSMS (hoac sqlcmd).
-- Chi luu van tay bam / chuoi BCrypt / thong tin chung chi. KHONG luu mat khau tho.
USE master;
GO
IF DB_ID(N'LAB5_HamBam') IS NULL
    CREATE DATABASE LAB5_HamBam;
GO
USE LAB5_HamBam;
GO
IF OBJECT_ID(N'dbo.HashHistory', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.HashHistory (
        id BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
        created_at DATETIME2(0) NOT NULL DEFAULT SYSDATETIME(),
        algorithm NVARCHAR(20) NOT NULL,
        input_label NVARCHAR(200) NOT NULL,
        digest_hex VARCHAR(256) NOT NULL
    );
END;
GO
IF OBJECT_ID(N'dbo.PasswordUsers', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.PasswordUsers (
        id BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
        username NVARCHAR(80) NOT NULL UNIQUE,
        bcrypt_hash VARCHAR(100) NOT NULL,
        created_at DATETIME2(0) NOT NULL DEFAULT SYSDATETIME()
    );
END;
GO
IF OBJECT_ID(N'dbo.CertificateHistory', N'U') IS NULL
BEGIN
    CREATE TABLE dbo.CertificateHistory (
        id BIGINT IDENTITY(1,1) NOT NULL PRIMARY KEY,
        created_at DATETIME2(0) NOT NULL DEFAULT SYSDATETIME(),
        subject NVARCHAR(200) NOT NULL,
        serial_hex VARCHAR(64) NOT NULL,
        sha256_fingerprint VARCHAR(128) NOT NULL
    );
END;
GO
SELECT DB_NAME() AS CurrentDatabase;
SELECT name FROM sys.tables ORDER BY name;
GO
