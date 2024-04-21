#include <stdio.h>
#include <string.h>

// Define constants for states
#define Q0 0
#define Q1 1
#define Q2 2
#define Q3 3
#define Q4 4
#define Q5 5
#define Q6 6
#define Q7 7
#define Q8 8
#define Q9 9
#define Q10 10
#define Q11 11
#define Q12 12
#define Q13 13
#define Q14 14
#define Q15 15
#define Q16 16
#define Q17 17
#define Q18 18
#define Q19 19
#define Q20 20
#define Q21 21
#define Q22 22
#define Q23 23
#define Q24 24
#define Q25 25
#define Q26 26
#define Q27 27
#define Q28 28
#define Q29 29
#define Q30 30
#define Q31 31
#define Q32 32
#define Q33 33
#define Q34 34
#define Q35 35
#define Q36 36

#define ERROR_STATE -1

int state;
int end;

void q0 (char c){
	if(c=='Q'){
		state=Q1;
	}else {
		state=ERROR_STATE;
	}
}

void q1 (char c){
	if(c=='M'){
		state=Q2;
	}else {
		state=ERROR_STATE;
	}
}

void q2 (char c){
	if(c=='E'){
		state=Q3;
	}else {
		state=ERROR_STATE;
	}
}

void q3 (char c){
	if(c=='9'){
		state=Q4;
	}else {
		state=ERROR_STATE;
	}
}

void q4 (char c){
	if(c=='U'){
		state=Q5;
	}else {
		state=ERROR_STATE;
	}
}

void q5 (char c){
	if(c=='i'){
		state=Q6;
	}else {
		state=ERROR_STATE;
	}
}

void q6 (char c){
	if(c=='F'){
		state=Q7;
	}else {
		state=ERROR_STATE;
	}
}

void q7 (char c){
	if(c=='H'){
		state=Q8;
	}else {
		state=ERROR_STATE;
	}
}

void q8 (char c){
	if(c=='c'){
		state=Q9;
	}else {
		state=ERROR_STATE;
	}
}

void q9 (char c){
	if(c=='I'){
		state=Q10;
	}else if(c=='W'){
		state=Q11;
	}else {
		state=ERROR_STATE;
	}
}

void q10 (char c){
	if(c=='z'){
		state=Q12;
	}else {
		state=ERROR_STATE;
	}
}

void q11 (char c){
	if(c=='c'){
		state=Q13;
	}else if(c=='J'){
		state=Q11;
	}else {
		state=ERROR_STATE;
	}
}

void q12 (char c){
	if(c=='i'){
		state=Q14;
	}else {
		state=ERROR_STATE;
	}
}

void q13 (char c){
	if(c=='I'){
		state=Q15;
	}else if(c=='W'){
		state=Q16;
	}else {
		state=ERROR_STATE;
	}
}

void q14 (char c){
	if(c=='c'){
		state=Q13;
	}else {
		state=ERROR_STATE;
	}
}

void q15 (char c){
	if(c=='z'){
		state=Q17;
	}else {
		state=ERROR_STATE;
	}
}

void q16 (char c){
	if(c=='Q'){
		state=Q18;
	}else if(c=='E'){
		state=Q3;
	}else if(c=='9'){
		state=Q4;
	}else if(c=='c'){
		state=Q13;
	}else if(c=='J'){
		state=Q16;
	}else {
		state=ERROR_STATE;
	}
}

void q17 (char c){
	if(c=='i'){
		state=Q19;
	}else {
		state=ERROR_STATE;
	}
}

void q18 (char c){
	if(c=='M'){
		state=Q20;
	}else {
		state=ERROR_STATE;
	}
}

void q19 (char c){
	if(c=='Q'){
		state=Q18;
	}else if(c=='E'){
		state=Q3;
	}else if(c=='9'){
		state=Q4;
	}else if(c=='c'){
		state=Q13;
	}else {
		state=ERROR_STATE;
	}
}

void q20 (char c){
	if(c=='E'){
		state=Q21;
	}else {
		state=ERROR_STATE;
	}
}

void q21 (char c){
	if(c=='9'){
		state=Q22;
	}else {
		state=ERROR_STATE;
	}
}

void q22 (char c){
	if(c=='U'){
		state=Q23;
	}else {
		state=ERROR_STATE;
	}
}

void q23 (char c){
	if(c=='i'){
		state=Q24;
	}else {
		state=ERROR_STATE;
	}
}

void q24 (char c){
	if(c=='F'){
		state=Q25;
	}else {
		state=ERROR_STATE;
	}
}

void q25 (char c){
	if(c=='H'){
		state=Q26;
	}else {
		state=ERROR_STATE;
	}
}

void q26 (char c){
	if(c=='c'){
		state=Q27;
	}else {
		state=ERROR_STATE;
	}
}

void q27 (char c){
	if(c=='I'){
		state=Q28;
	}else if(c=='W'){
		state=Q29;
	}else {
		state=ERROR_STATE;
	}
}

void q28 (char c){
	if(c=='z'){
		state=Q30;
	}else {
		state=ERROR_STATE;
	}
}

void q29 (char c){
	if(c=='c'){
		state=Q31;
	}else if(c=='J'){
		state=Q29;
	}else {
		state=ERROR_STATE;
	}
}

void q30 (char c){
	if(c=='i'){
		state=Q32;
	}else {
		state=ERROR_STATE;
	}
}

void q31 (char c){
	if(c=='I'){
		state=Q33;
	}else if(c=='W'){
		state=Q34;
	}else {
		state=ERROR_STATE;
	}
}

void q32 (char c){
	if(c=='c'){
		state=Q31;
	}else {
		state=ERROR_STATE;
	}
}

void q33 (char c){
	if(c=='z'){
		state=Q35;
	}else {
		state=ERROR_STATE;
	}
}

void q34 (char c){
	if(c=='Q'){
		state=Q18;
	}else if(c=='E'){
		state=Q21;
	}else if(c=='9'){
		state=Q22;
	}else if(c=='c'){
		state=Q31;
	}else if(c=='J'){
		state=Q34;
	}else {
		state=ERROR_STATE;
	}
}

void q35 (char c){
	if(c=='i'){
		state=Q36;
	}else {
		state=ERROR_STATE;
	}
}

void q36 (char c){
	if(c=='Q'){
		state=Q18;
	}else if(c=='E'){
		state=Q21;
	}else if(c=='9'){
		state=Q22;
	}else if(c=='c'){
		state=Q31;
	}else {
		state=ERROR_STATE;
	}
}

int parser(char s[]){
	state=Q0;
	end=-1;
	for(size_t i=0;i<strlen(s);i++){
		char c=s[i];
		switch(state){
			case Q0:{
				q0(c);
				break;
			}
			case Q1:{
				q1(c);
				break;
			}
			case Q2:{
				q2(c);
				break;
			}
			case Q3:{
				q3(c);
				break;
			}
			case Q4:{
				q4(c);
				break;
			}
			case Q5:{
				q5(c);
				break;
			}
			case Q6:{
				q6(c);
				break;
			}
			case Q7:{
				q7(c);
				break;
			}
			case Q8:{
				q8(c);
				break;
			}
			case Q9:{
				q9(c);
				break;
			}
			case Q10:{
				q10(c);
				break;
			}
			case Q11:{
				q11(c);
				break;
			}
			case Q12:{
				q12(c);
				break;
			}
			case Q13:{
				q13(c);
				break;
			}
			case Q14:{
				q14(c);
				break;
			}
			case Q15:{
				q15(c);
				break;
			}
			case Q16:{
				end=i;
				q16(c);
				break;
			}
			case Q17:{
				q17(c);
				break;
			}
			case Q18:{
				q18(c);
				break;
			}
			case Q19:{
				end=i;
				q19(c);
				break;
			}
			case Q20:{
				q20(c);
				break;
			}
			case Q21:{
				q21(c);
				break;
			}
			case Q22:{
				q22(c);
				break;
			}
			case Q23:{
				q23(c);
				break;
			}
			case Q24:{
				q24(c);
				break;
			}
			case Q25:{
				q25(c);
				break;
			}
			case Q26:{
				q26(c);
				break;
			}
			case Q27:{
				q27(c);
				break;
			}
			case Q28:{
				q28(c);
				break;
			}
			case Q29:{
				q29(c);
				break;
			}
			case Q30:{
				q30(c);
				break;
			}
			case Q31:{
				q31(c);
				break;
			}
			case Q32:{
				q32(c);
				break;
			}
			case Q33:{
				q33(c);
				break;
			}
			case Q34:{
				end=i;
				q34(c);
				break;
			}
			case Q35:{
				q35(c);
				break;
			}
			case Q36:{
				end=i;
				q36(c);
				break;
			}
			case ERROR_STATE:{
				return end;
			}
			default:{
				break;
			}
		}
	}
	return end;
}

int parseString(char inputString[]){
	size_t length=strlen(inputString);
	int countParsedString=0;
	for(size_t i=0;i<length;){
		char substring[length - i + 1];
		strcpy(substring, &inputString[i]);
		int idx=parser(substring);
		if(idx!=-1){
			printf("Next parsed string [%ld;%ld]: ",i+1,i+idx);
			for(int x=0;x<idx;x++){
				printf("%c",substring[x]);
			}
			printf("\n");
			countParsedString++;
			i=i+idx;
		}else{
			i=i+1;
		}
		state=Q0;
	}
	return countParsedString;
}

int main(){
	printf("Enter your input string: ");
	char inputString[1000];
	fgets(inputString,1000,stdin);
	int countParsedString=parseString(inputString);
	if(countParsedString!=0) {
		printf("I found %d parsed strings from your input string.\n", countParsedString);
	} else{
		printf("I don't found parse string from your input string.\n");
	}
	return 0;
}