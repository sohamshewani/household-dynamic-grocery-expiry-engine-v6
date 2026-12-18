.PHONY: build test clean

build:
	python3 -m pip install -r requirements.txt
	python3 -m javac -d build src/main/java

test:
	python3 -m pytest tests/

clean:
	rm -rf build