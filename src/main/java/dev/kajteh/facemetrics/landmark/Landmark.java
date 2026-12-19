package dev.kajteh.facemetrics.landmark;

import org.jetbrains.annotations.NotNull;

public enum Landmark {
    MOUTH_LEFT("Lewy kącik ust"),
    MOUTH_RIGHT("Prawy kącik ust"),
    MOUTH_MIDDLE("Mouth Middle"),
    LOWER_LIP_CENTER("Lower Lip Center"),

    CUPID_BOW("Cupid's Bow"),
    INNER_CUPID_BOW("Inner Cupid's Bow"),

    CHEEKBONE_LEFT("Lewa kość policzkowa"),
    CHEEKBONE_RIGHT("Prawa kość policzkowa"),

    UPPER_JAW_ANGLE_LEFT("Left Upper Jaw Angle"),
    UPPER_JAW_ANGLE_RIGHT("Right Upper Jaw Angle"),

    NOSE_LEFT("Lewa Strona Nosa"),
    NOSE_RIGHT("Prawa Strona Nosa"),
    LEFT_NOSE_BRIDGE("Left Nose Bridge"),
    RIGHT_NOSE_BRIDGE("Right Nose Bridge"),
    NOSE_BOTTOM("Nose Bottom"),
    NASAL_BASE("Nasal Base"),

    HAIRLINE("Linia włosów (Hairline)"),
    CHIN_BOTTOM("Podbródek (Chin bottom)"),

    TEMPLE_LEFT("Left Temple"),
    TEMPLE_RIGHT("Right Temple"),

    PUPIL_LEFT("Left Pupil"),
    PUPIL_RIGHT("Right Pupil"),

    LOWER_JAW_ANGLE_LEFT("Lower Left Jaw Angle"),
    LOWER_JAW_ANGLE_RIGHT("Lower Right Jaw Angle"),

    CHIN_LEFT("Left Chin"),
    CHIN_RIGHT("Right Chin"),

    LEFT_LATERAL_CANTHUS("Left Lateral Canthus"),
    LEFT_MEDIAL_CANTHUS("Left Medial Canthus"),
    LEFT_UPPER_EYELID("Left Upper Eyelid"),
    LEFT_LOWER_EYELID("Left Lower Eyelid"),

    LEFT_HOOD_END("Left Hood End"),
    LEFT_BROW_HEAD("Left Brow Head"),
    LEFT_BROW_INNER("Left Brow Inner Corner"),
    LEFT_BROW_ARCH("Left Brow Arch"),
    LEFT_BROW_PEAK("Left Brow Peak"),
    LEFT_BROW_TAIL("Left Brow Tail"),
    LEFT_UPPER_EYELID_CREASE("Left Upper Eyelid Crease"),

    RIGHT_LATERAL_CANTHUS("Right Lateral Canthus"),
    RIGHT_MEDIAL_CANTHUS("Right Medial Canthus"),
    RIGHT_UPPER_EYELID("Right Upper Eyelid"),
    RIGHT_LOWER_EYELID("Right Lower Eyelid"),

    RIGHT_HOOD_END("Right Hood End"),
    RIGHT_BROW_HEAD("Right Brow Head"),
    RIGHT_BROW_INNER("Right Brow Inner Corner"),
    RIGHT_BROW_ARCH("Right Brow Arch"),
    RIGHT_BROW_PEAK("Right Brow Peak"),
    RIGHT_BROW_TAIL("Right Brow Tail"),
    RIGHT_UPPER_EYELID_CREASE("Right Upper Eyelid Crease"),;

    private final String label;

    Landmark(@NotNull String label) {
        this.label = label;
    }

    public @NotNull String getLabel() {
        return this.label;
    }
}