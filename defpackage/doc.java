package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.locks.ReentrantLock;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.record.RecordDescription;
import ru.ok.android.externcalls.sdk.record.RecordManager;

/* loaded from: classes.dex */
public final class doc implements boc {
    public final ReentrantLock X = new ReentrantLock(true);
    public final grd Y;
    public final grd Z;
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public qod w0;
    public final r7e x0;
    public final grd y0;
    public final grd z0;

    public doc(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.o = t97Var4;
        grd grdVarA = hrd.a(eoc.d);
        this.Y = grdVarA;
        this.Z = grdVarA;
        this.x0 = new r7e(new vfc(4));
        grd grdVarA2 = hrd.a(null);
        this.y0 = grdVarA2;
        this.z0 = grdVarA2;
    }

    public final RecordManager b() {
        Conversation conversationA = ((bt3) this.a.getValue()).a();
        if (conversationA != null) {
            return conversationA.getRecordManager();
        }
        return null;
    }

    public final void c(foc focVar) {
        grd grdVar;
        Object value;
        udd.P("ScreenRecordControllerTag", "release record state with " + focVar, new Object[0]);
        do {
            grdVar = this.Y;
            value = grdVar.getValue();
        } while (!grdVar.b(value, eoc.a(eoc.d, focVar, null, false, 6)));
        qod qodVar = this.w0;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        this.w0 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(defpackage.foc r18) {
        /*
            r17 = this;
            r0 = r17
        L2:
            grd r1 = r0.Y
            java.lang.Object r2 = r1.getValue()
            r3 = r2
            eoc r3 = (defpackage.eoc) r3
            ru.ok.android.externcalls.sdk.record.RecordManager r4 = r17.b()
            r5 = 0
            if (r4 == 0) goto L4e
            ru.ok.android.externcalls.sdk.record.RecordDescription r4 = r4.getRecordDescription()
            if (r4 == 0) goto L4e
            m5c r6 = r4.getType()
            int r6 = r6.ordinal()
            r7 = 1
            if (r6 == 0) goto L28
            if (r6 == r7) goto L2a
            r8 = 2
            if (r6 == r8) goto L2b
        L28:
            r8 = r7
            goto L2b
        L2a:
            r8 = 3
        L2b:
            if (r8 != r7) goto L2e
            goto L4e
        L2e:
            aoc r5 = new aoc
            long r10 = r4.getMovieId()
            long r6 = r4.getMovieId()
            java.lang.String r12 = java.lang.String.valueOf(r6)
            ru.ok.android.externcalls.sdk.id.ParticipantId r6 = r4.getInitiator()
            le1 r13 = defpackage.xja.b(r6)
            long r14 = r4.getStart()
            r9 = r5
            r16 = r8
            r9.<init>(r10, r12, r13, r14, r16)
        L4e:
            r4 = 4
            r6 = 0
            r7 = r18
            eoc r3 = defpackage.eoc.a(r3, r7, r5, r6, r4)
            boolean r1 = r1.b(r2, r3)
            if (r1 == 0) goto L2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.doc.d(foc):void");
    }

    @Override // ru.ok.android.externcalls.sdk.events.RecordEventListener
    public final void onRecordDataChanged() {
        udd.P("ScreenRecordControllerTag", "onRecordDataChanged", new Object[0]);
        d(foc.c);
    }

    @Override // ru.ok.android.externcalls.sdk.events.RecordEventListener
    public final void onRecordError(String str) {
        udd.P("ScreenRecordControllerTag", "onRecordError: " + str, new Object[0]);
        c(foc.b);
        c(foc.c);
    }

    @Override // ru.ok.android.externcalls.sdk.events.RecordEventListener
    public final void onRecordStarted() {
        RecordDescription recordDescription;
        RecordManager recordManagerB = b();
        if (recordManagerB == null || (recordDescription = recordManagerB.getRecordDescription()) == null) {
            return;
        }
        udd.P("ScreenRecordControllerTag", "onRecordStarted: data = " + recordDescription, new Object[0]);
        long start = recordDescription.getStart();
        if (this.w0 == null) {
            this.w0 = xs7.E((ro1) this.b.getValue(), null, null, new coc(this, start, null), 3);
        }
        d(foc.a);
    }

    @Override // ru.ok.android.externcalls.sdk.events.RecordEventListener
    public final void onRecordStopped(ConversationParticipant conversationParticipant) {
        ParticipantId externalId;
        ConversationParticipant me2;
        ParticipantId externalId2;
        udd.P("ScreenRecordControllerTag", "onRecordStopped: stoppedBy = " + conversationParticipant, new Object[0]);
        aoc aocVar = ((eoc) this.Z.getValue()).b;
        le1 le1VarB = null;
        le1 le1Var = aocVar != null ? aocVar.c : null;
        if (le1Var != null) {
            Conversation conversationA = ((bt3) this.a.getValue()).a();
            if (le1Var.equals((conversationA == null || (me2 = conversationA.getMe()) == null || (externalId2 = me2.getExternalId()) == null) ? null : xja.b(externalId2))) {
                if (conversationParticipant != null && (externalId = conversationParticipant.getExternalId()) != null) {
                    le1VarB = xja.b(externalId);
                }
                if (!le1Var.equals(le1VarB)) {
                    ((py0) ((vx0) this.c.getValue())).C0.g(wa.a);
                }
            }
        }
        c(foc.c);
    }
}
