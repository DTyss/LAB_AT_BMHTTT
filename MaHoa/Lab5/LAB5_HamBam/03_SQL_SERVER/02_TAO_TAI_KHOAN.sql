-- Tao login + user cho bai LAB5 (chi dung tren may ca nhan). Mat khau: LabUser@2026
USE master;
GO
IF NOT EXISTS (SELECT 1 FROM sys.server_principals WHERE name = N'lab5_user')
    CREATE LOGIN lab5_user WITH PASSWORD = N'LabUser@2026', CHECK_POLICY = OFF;
GO
USE LAB5_HamBam;
GO
IF NOT EXISTS (SELECT 1 FROM sys.database_principals WHERE name = N'lab5_user')
    CREATE USER lab5_user FOR LOGIN lab5_user;
GO
ALTER ROLE db_datareader ADD MEMBER lab5_user;
ALTER ROLE db_datawriter ADD MEMBER lab5_user;
GO
SELECT N'lab5_user ready' AS Status;
GO
