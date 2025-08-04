package defpackage;

import java.text.SimpleDateFormat;

/* loaded from: classes.dex */
public abstract class v14 {
    public static final boolean a;
    public static final ea3 b;
    public static final /* synthetic */ u14 c;

    static {
        Object kccVar;
        ete.b(new Exception(), hwf.class.getSimpleName());
        new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        new ea3(false);
        a = true;
        try {
            Object objNewInstance = Class.forName("kotlinx.coroutines.debug.internal.ByteBuddyDynamicAttach").getConstructors()[0].newInstance(null);
            ete.g(1, objNewInstance);
            kccVar = (u16) objNewInstance;
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        b = new ea3(true);
        c = new u14();
    }
}
