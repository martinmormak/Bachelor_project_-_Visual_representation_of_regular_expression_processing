Q0 = 0
Q1 = 1
Q2 = 2
ERROR_STATE = -1

def q0 (c):
	global state;
	if c=='0':
		state=Q1;
	elif c=='1':
		state=Q2;
	else:
		state=ERROR_STATE;

def q1 (c):
	global state;
	state=ERROR_STATE;

def q2 (c):
	global state;
	if c=='0':
		state=Q2;
	elif c=='1':
		state=Q2;
	else:
		state=ERROR_STATE;

def parser(s):
	global state;
	state=Q0;
	end=-1;
	for i in range(len(s)):
		c=s[i];
		if state==Q0:
			q0(c);
		elif state==Q1:
			end=i;
			q1(c);
		elif state==Q2:
			end=i;
			q2(c);
		else:
			return end;
	return end;

def parseString(inputString):
	countParsedString=0;
	i=0;
	while i<len(inputString):
		substring=inputString[i:];
		idx=parser(substring);
		if idx!=-1:
			print("Next parsed string [",i+1,";",i+idx,"]: ",substring[:idx]);
			countParsedString=countParsedString+1;
			i=i+idx;
		else:
			i=i+1;
		state=Q0;
	return countParsedString;

print("Enter your input string: ");
inputString=input();
inputString=inputString+'\n';countParsedString=parseString(inputString);
if countParsedString!=0:
	print("I found ",countParsedString," parsed strings from your input string.");
else:
	print("I don't found parse string from your input string.");