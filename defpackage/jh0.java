package defpackage;

/* loaded from: classes2.dex */
public class jh0 extends kh0 {
    public final uae b;

    public jh0(uae uaeVar) {
        this(Long.MIN_VALUE, uaeVar);
    }

    @Override // defpackage.kh0
    public String toString() {
        StringBuilder sb = new StringBuilder("BaseErrorEvent{error=");
        sb.append(this.b);
        sb.append(", requestId=");
        return m4b.i(sb, this.a, '}');
    }

    public jh0(long j, uae uaeVar) {
        super(j);
        this.b = uaeVar;
    }
}
