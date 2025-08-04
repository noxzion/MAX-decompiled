package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class um2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ i22 Z;
    public final /* synthetic */ nn2 w0;
    public final /* synthetic */ Long x0;
    public final /* synthetic */ pt8 y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public um2(String str, i22 i22Var, nn2 nn2Var, Long l, pt8 pt8Var, Continuation continuation) {
        super(2, continuation);
        this.Y = str;
        this.Z = i22Var;
        this.w0 = nn2Var;
        this.x0 = l;
        this.y0 = pt8Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((um2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new um2(this.Y, this.Z, this.w0, this.x0, this.y0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String str;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            i22 i22Var = this.Z;
            Pattern pattern = i22Var.J() ? ehe.c : ehe.e;
            Pattern pattern2 = gla.a;
            String strReplace = this.Y;
            Matcher matcher = pattern.matcher(strReplace);
            loop0: while (true) {
                str = strReplace;
                while (matcher.find()) {
                    Matcher matcher2 = pattern2.matcher(str);
                    boolean z = false;
                    while (matcher2.find() && matcher2.start() <= matcher.end()) {
                        if (matcher2.group().contains(matcher.group())) {
                            z = true;
                        }
                    }
                    if (!z && matcher.group().contains("/\ufeff")) {
                        break;
                    }
                }
                strReplace = str.replace(matcher.group(), matcher.group().replace("/\ufeff", String.valueOf('/')));
            }
            h29 h29Var = this.w0.x0;
            pt8 pt8Var = this.y0;
            jv5 jv5VarA = pt8Var != null ? pt8Var.a() : null;
            this.X = 1;
            if (h29.b(h29Var, i22Var.a, str, this.x0, jv5VarA, this, 16) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
