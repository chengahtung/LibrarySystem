/* =========================================================
   Database: TESTDB
   Schema  : librarysystem
   Table   : book
   ========================================================= */

-- Ensure database exists
IF DB_ID('TESTDB') IS NULL
BEGIN
    PRINT 'Database TESTDB does not exist.';
    RETURN;
END
GO

USE TESTDB;
GO

-- Ensure schema exists
IF NOT EXISTS (
    SELECT 1
    FROM sys.schemas
    WHERE name = 'librarysystem'
)
BEGIN
    EXEC('CREATE SCHEMA librarysystem');
END
GO

-- Create table if not exists
IF NOT EXISTS (
    SELECT 1
    FROM sys.tables t
    JOIN sys.schemas s ON t.schema_id = s.schema_id
    WHERE t.name = 'book'
      AND s.name = 'librarysystem'
)
BEGIN
    CREATE TABLE librarysystem.book (
        id BIGINT IDENTITY(1,1) PRIMARY KEY,
        title NVARCHAR(255) NOT NULL,
        author NVARCHAR(255) NOT NULL,
        genre NVARCHAR(100) NULL,
        created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
        updated_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME()
    );
END
GO

-- Create index on title
IF NOT EXISTS (
    SELECT 1 FROM sys.indexes
    WHERE name = 'IDX_Books_title'
      AND object_id = OBJECT_ID('librarysystem.book')
)
BEGIN
    CREATE INDEX IDX_Books_title
    ON librarysystem.book(title);
END
GO

-- Create index on author
IF NOT EXISTS (
    SELECT 1 FROM sys.indexes
    WHERE name = 'IDX_Books_author'
      AND object_id = OBJECT_ID('librarysystem.book')
)
BEGIN
    CREATE INDEX IDX_Books_author
    ON librarysystem.book(author);
END
GO

-- Create index on genre
IF NOT EXISTS (
    SELECT 1 FROM sys.indexes
    WHERE name = 'IDX_Books_genre'
      AND object_id = OBJECT_ID('librarysystem.book')
)
BEGIN
    CREATE INDEX IDX_Books_genre
    ON librarysystem.book(genre);
END
GO
