# Digital Wallet (INF151 TP) - Terminal version

## Compile and run (JDK 17+)
    # Linux / macOS
    mkdir -p out && javac -d out $(find src -name "*.java")
    # Windows PowerShell
    mkdir out; javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName

    java -cp out wallet.Main          # the application
    java -cp out wallet.RecetteCheck  # checks CR-01 .. CR-04

## Demo accounts
admin/admin123 (administrator), alice/alice123 (client, 50000 XAF + 100 USD), bob/bob123 (merchant)

## Layers
ui -> service (interfaces) -> repository (interfaces) -> model
