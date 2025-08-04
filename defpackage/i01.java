package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.android.externcalls.sdk.audio.CallsAudioDeviceInfo;

/* loaded from: classes.dex */
public final class i01 extends l5e implements m26 {
    public /* synthetic */ CallsAudioDeviceInfo X;
    public /* synthetic */ u81 Y;
    public /* synthetic */ boolean Z;
    public final /* synthetic */ u01 w0;
    public final /* synthetic */ t97 x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i01(u01 u01Var, t97 t97Var, Continuation continuation) {
        super(4, continuation);
        this.w0 = u01Var;
        this.x0 = t97Var;
    }

    @Override // defpackage.m26
    public final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        i01 i01Var = new i01(this.w0, this.x0, (Continuation) obj4);
        i01Var.X = (CallsAudioDeviceInfo) obj;
        i01Var.Y = (u81) obj2;
        i01Var.Z = zBooleanValue;
        jue jueVar = jue.a;
        i01Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        hy7 hy7Var;
        hy7 hy7Var2;
        l31 l31VarB;
        wx3.H(obj);
        CallsAudioDeviceInfo callsAudioDeviceInfo = this.X;
        u81 u81Var = this.Y;
        boolean z = this.Z;
        u01 u01Var = this.w0;
        grd grdVar = u01Var.x0;
        do {
            value = grdVar.getValue();
            wp0 wp0Var = (wp0) value;
            hy7Var = u81Var.r;
            hy7Var2 = hy7.o;
            if (u81Var.g && !(u81Var.e instanceof a65) && ((kb5) ((jb5) this.x0.getValue())).p()) {
                hy7Var2 = z ? hy7.b : hy7.a;
            }
            l31VarB = au7.b(callsAudioDeviceInfo, u01Var.c.u());
            wp0Var.getClass();
        } while (!grdVar.b(value, new wp0(hy7Var, u81Var.q, hy7Var2, l31VarB)));
        return jue.a;
    }
}
