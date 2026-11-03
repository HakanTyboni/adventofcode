#!/usr/bin/env bash
# Skapar en ny dag från template/.   ./new.sh 2015 2
set -euo pipefail
cd "$(dirname "$0")"

year=${1:?Användning: ./new.sh ÅR DAG}
day=${2:?Användning: ./new.sh ÅR DAG}
dir="$year/$day"

if [ -e "$dir" ]; then
  echo "$dir finns redan" >&2
  exit 1
fi

mkdir -p "$year"
cp -r template "$dir"
sed -i "s/YYYY\.D/$year.$day/" "$dir/solution.clj"
echo "Skapade $dir"
