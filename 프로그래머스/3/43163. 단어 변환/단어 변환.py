def solution(begin, target, words):

    v = set()
    v.add(begin)
    s = []
    s.append([begin, 0])
    
    while s:
        [p, cnt] = s.pop();
        
        if p == target:
            return cnt
    
        for w in words:
            if isPossible(p, w) and w not in v:
                v.add(w)
                s.append([w, cnt + 1])
    
    return 0

def isPossible(p, w):
    cnt = 0
    
    # 모든 단어의 길이는 같습니다.
    for i, _ in enumerate(p):
        if p[i] == w[i]:
            cnt += 1
        
    return True if len(p) - 1 == cnt else False
                