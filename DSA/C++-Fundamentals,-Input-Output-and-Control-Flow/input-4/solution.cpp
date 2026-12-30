#include <bits/stdc++.h>
using namespace std;

int main() {
    string s;
    getline(cin,s);
    bool valid=!s.empty();
    int start=0;
    int value=0;
    if(valid && s[0]=='-'){
        start=1;
        if(s.length()==1){
            valid=false;
        }
    }
    for(int i=start;valid&&i<s.length();i++){
        if(s[i]<'0'||s[i]>'9'){
            valid=false;
            break;
        }
        value=value*10+(s[i]-'0');
        if(value>100){
            valid=false;
            break;
        }
    }
    if(valid){
        cout<<"Valid\n";
    }else{
        cout<<"Invalid\n";
    }
    return 0;
}