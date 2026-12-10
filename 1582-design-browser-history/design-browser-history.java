class BrowserHistory {
    List <String> list;
    int pos=0,w=0;
    public BrowserHistory(String homepage) {
        list=new ArrayList<>();
        list.add(homepage);
    }
    
    public void visit(String url) 
    {
        pos++;
        if (pos < list.size()) 
        {
            list.set(pos, url);
        } 
        else 
        {
            list.add(url); 
        }
        w = pos;
    }
    
    public String back(int steps) {
        int l=pos-steps;
        if(l<=0)
        {
            pos=0;
            return list.get(0);
        }
        else
        {
            pos=l;
            return list.get(l);
        }
    }
    
    public String forward(int steps) {
        int f=pos+steps;
        if(f>=w)
        {
            pos=w;
            return list.get(w);
        }
        else
        {
            pos=f;
            return list.get(f);
        }
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */