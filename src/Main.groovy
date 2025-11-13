package com.example
import com.example.Person
import picocli.CommandLine
import picocli.CommandLine.Command
import picocli.CommandLine.Option
import picocli.CommandLine.Help.Ansi

@Command(name = "demo", mixinStandardHelpOptions = true, description = "Demo CLI")
class Main implements Runnable {

    @Option(names = ["-n", "--name"], description = "Your name")
    String name = "world"

    void run() {
        // Color output
        println Ansi.AUTO.string("@|bold,green Hello ${name}!|@")

        // Simple prompt
        print "Enter a number: "
        def line = System.console()?.readLine() ?: new Scanner(System.in).nextLine()
        println "You typed: $line"
    }

    static void main(String[] args) {
        new CommandLine(new Main()).execute(args)
    }
}