#!/usr/bin/env bash
# Skapar en ny dag från template/.   ./new.sh 2015 2  ->  year_2015/day_02/
set -euo pipefail
cd "$(dirname "$0")"

year=${1:?Användning: ./new.sh ÅR DAG}
day=$(printf '%02d' "$((10#${2:?Användning: ./new.sh ÅR DAG}))")
dir="year_$year/day_$day"

if [ -e "$dir" ]; then
  echo "$dir finns redan" >&2
  exit 1
fi

mkdir -p "year_$year"
cp -r template "$dir"
sed -i "s/year-YYYY\.day-DD/year-$year.day-$day/" "$dir/solution.clj"
echo "Skapade $dir"
