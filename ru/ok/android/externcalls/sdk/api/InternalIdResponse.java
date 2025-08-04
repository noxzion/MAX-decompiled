package ru.ok.android.externcalls.sdk.api;

import defpackage.h67;
import defpackage.m67;
import defpackage.yc5;
import java.io.IOException;
import ru.ok.android.api.json.JsonTypeMismatchException;

/* loaded from: classes2.dex */
public class InternalIdResponse {
    public static final h67 PARSER = new yc5(26);
    public final String error;
    public final String name;
    public final long okId;

    public InternalIdResponse(long j, String str, String str2) {
        this.okId = j;
        this.name = str;
        this.error = str2;
    }

    public static InternalIdResponse parse(m67 m67Var) throws JsonTypeMismatchException, IOException {
        m67Var.s();
        long jW = 0;
        String strH = null;
        String strH2 = null;
        while (m67Var.hasNext()) {
            String strT = m67Var.T();
            strT.getClass();
            switch (strT) {
                case "name":
                    strH = m67Var.H();
                    break;
                case "error":
                    strH2 = m67Var.H();
                    break;
                case "ok_id":
                    jW = m67Var.w();
                    break;
                default:
                    m67Var.z();
                    break;
            }
        }
        m67Var.q();
        return new InternalIdResponse(jW, strH, strH2);
    }
}
