class BrowserHistory {

Deque<String> chs; 
Deque<String> fhs;
    public BrowserHistory(String homepage) {
        chs= new ArrayDeque<>();
        fhs= new ArrayDeque<>();
        chs.push(homepage);
    }
    
    public void visit(String url) {
        chs.push(url);
        if(fhs.size()>0) fhs.clear();
    }
    
    public String back(int steps) {
        while(steps-- > 0){ 
            if(chs.size()>1) fhs.push(chs.pop());
            else break;
        }
        return chs.peek(); 
    }
    
    public String forward(int steps) {
        while(steps-->0) {
            if(!fhs.isEmpty()){
            chs.push(fhs.pop());
        }
        else break;
        }
        return chs.peek();
    }
}
