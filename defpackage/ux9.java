package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class ux9 extends x26 implements k26 {
    public static final ux9 a = new ux9(3, vx9.class, "register", "register(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        vx9 vx9Var = (vx9) obj;
        zvc zvcVar = (zvc) obj2;
        long j = vx9Var.a;
        jue jueVar = jue.a;
        if (j <= 0) {
            ((yvc) zvcVar).X = jueVar;
        } else {
            p36 p36Var = new p36(zvcVar, 14, vx9Var);
            yvc yvcVar = (yvc) zvcVar;
            hu3 hu3Var = yvcVar.a;
            yvcVar.c = ek8.z(hu3Var).invokeOnTimeout(j, p36Var, hu3Var);
        }
        return jueVar;
    }
}
