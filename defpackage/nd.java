package defpackage;

import android.content.Context;
import android.location.Geocoder;
import android.util.Size;
import java.util.Locale;

/* loaded from: classes2.dex */
public final /* synthetic */ class nd implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ t97 b;
    public final /* synthetic */ Context c;

    public /* synthetic */ nd(t97 t97Var, Context context, int i) {
        this.a = i;
        this.b = t97Var;
        this.c = context;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return new Geocoder(this.c, (Locale) this.b.getValue());
            case 1:
                ((tf4) this.b.getValue()).getClass();
                Size sizeI = tf4.i(this.c);
                return Integer.valueOf(Math.max(sizeI.getWidth(), sizeI.getHeight()));
            case 2:
                ((tf4) this.b.getValue()).getClass();
                Size sizeI2 = tf4.i(this.c);
                int iMin = (int) ((Math.min(sizeI2.getWidth(), sizeI2.getHeight()) / 3.0f) * 2.0f);
                if (iMin < 400) {
                    iMin = 400;
                }
                return Integer.valueOf(iMin);
            default:
                ((tf4) this.b.getValue()).getClass();
                Size sizeI3 = tf4.i(this.c);
                return Integer.valueOf(Math.max(sizeI3.getWidth(), sizeI3.getHeight()));
        }
    }

    public /* synthetic */ nd(Context context, r7e r7eVar) {
        this.a = 0;
        this.c = context;
        this.b = r7eVar;
    }
}
