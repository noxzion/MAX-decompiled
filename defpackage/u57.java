package defpackage;

import com.google.firebase.encoders.EncodingException;
import java.util.Map;

/* loaded from: classes.dex */
public final /* synthetic */ class u57 implements is9 {
    public final /* synthetic */ int a;

    public /* synthetic */ u57(int i) {
        this.a = i;
    }

    @Override // defpackage.gx4
    public final void a(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                js9 js9Var = (js9) obj2;
                js9Var.a(thb.g, entry.getKey());
                js9Var.a(thb.h, entry.getValue());
                return;
            default:
                throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }
    }
}
