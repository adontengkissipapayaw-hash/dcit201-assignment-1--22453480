<?php
declare(strict_types=1);

// Name: Papa Yaw Mensah Adonteng-Kissi
// Student ID: 22453480
// Question 4: Abstraction - Report Exporters

interface Exportable
{
    public function export(array $rows): string;
    public function getFileExtension(): string;
}

trait Timestampable
{
    public function stamp(string $date): string
    {
        return "Generated on " . $date;
    }
}

abstract class ReportExporter implements Exportable
{
    use Timestampable;

    public function __construct(
        protected string $title,
        protected string $date
    ) {
    }

    abstract protected function formatHeader(array $columns): string;
    abstract protected function formatRow(array $row): string;

    protected function formatFooter(int $count): string
    {
        return "Records: " . $count . "\n" . $this->stamp($this->date);
    }

    final public function export(array $rows): string
    {
        $output = $this->title . "\n";

        if ($rows === []) {
            return $output . $this->formatFooter(0);
        }

        $columns = array_keys($rows[0]);
        $output .= $this->formatHeader($columns) . "\n";

        foreach ($rows as $row) {
            $output .= $this->formatRow($row) . "\n";
        }

        return $output . $this->formatFooter(count($rows));
    }
}

class CsvExporter extends ReportExporter
{
    protected function formatHeader(array $columns): string
    {
        return implode(",", array_map(
            fn($value) => '"' . str_replace('"', '""', (string) $value) . '"',
            $columns
        ));
    }

    protected function formatRow(array $row): string
    {
        return implode(",", array_map(
            fn($value) => '"' . str_replace('"', '""', (string) $value) . '"',
            array_values($row)
        ));
    }

    public function getFileExtension(): string
    {
        return "csv";
    }
}

class MarkdownExporter extends ReportExporter
{
    protected function formatHeader(array $columns): string
    {
        $header = "| " . implode(" | ", $columns) . " |";
        $separator = "|" . str_repeat(" --- |", count($columns));
        return $header . "\n" . $separator;
    }

    protected function formatRow(array $row): string
    {
        return "| " . implode(" | ", array_map(
            fn($value) => (string) $value,
            array_values($row)
        )) . " |";
    }

    public function getFileExtension(): string
    {
        return "md";
    }
}

function saveReport(
    Exportable $e,
    array $rows,
    string $basename
): string {
    $outputFolder = __DIR__ . "/output";

    if (!is_dir($outputFolder)) {
        mkdir($outputFolder, 0777, true);
    }

    $filename = $outputFolder . "/" . $basename . "." . $e->getFileExtension();
    file_put_contents($filename, $e->export($rows));

    return $filename;
}

// TEST PROGRAM
echo "===== REPORT EXPORT SYSTEM =====\n\n";

$students = [
    ["Name" => "John", "Student ID" => "22450001", "Score" => 85],
    ["Name" => "Mary", "Student ID" => "22450002", "Score" => 76],
    ["Name" => "Peter", "Student ID" => "22450003", "Score" => 68]
];

$csv = new CsvExporter("Student Academic Scores", date('Y-m-d'));
$markdown = new MarkdownExporter("# Student Academic Scores", date('Y-m-d'));

echo "CSV REPORT:\n";
echo $csv->export($students) . "\n\n";

echo "MARKDOWN REPORT:\n";
echo $markdown->export($students) . "\n\n";

echo "Saving reports:\n";
$csvPath = saveReport($csv, $students, "student_scores");
$markdownPath = saveReport($markdown, $students, "student_scores");

echo "CSV saved to: " . $csvPath . "\n";
echo "Markdown saved to: " . $markdownPath . "\n";

echo "\nAbstract class test:\n";
try {
    eval('$report = new ReportExporter("Test Report", date("Y-m-d"));');
} catch (Throwable $e) {
    echo "Rejected: ReportExporter is abstract and cannot be instantiated directly.\n";
    echo "PHP message: " . $e->getMessage() . "\n";
}
