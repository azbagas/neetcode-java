#!/usr/bin/env bash

GREEN='\033[0;32m'
RED='\033[0;31m'
NC='\033[0m'

echo -e "${GREEN}Enter the solution name (topic/P0001ProblemName):${NC}"
read -e input

# Strip .java if accidentally typed
input="${input%.java}"

topic=$(dirname "$input")
class_name=$(basename "$input")

if [ "$topic" = "." ] || [ -z "$class_name" ]; then
    echo -e "${RED}Error: Please include a topic folder (e.g., arrays/P0001TwoSum)${NC}"
    exit 1
fi

target_dir="src/$topic"
target_file="$target_dir/$class_name.java"

if [ ! -d "$target_dir" ]; then
    mkdir -p "$target_dir"
    echo -e "${GREEN}Created folder: $target_dir${NC}"
fi

cat <<EOF > "$target_file"
package $topic;

public class $class_name {

    public void solve() {
        
    }

    // Local test runner
    public static void main(String[] args) {
        $class_name solution = new $class_name();
        
        solution.solve();
    }
}
EOF

touch "$target_dir/$class_name.excalidraw"

echo -e "${GREEN}File created successfully at $target_file. \nHappy solving!${NC}"