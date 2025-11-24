package com.trainer_comparable;

public record Trainer(Integer id, String name, Double salary, Integer exYear) implements Comparable<Trainer>
{

    public int compareTo(Trainer ey2)
    {
            return Integer.compare(this.exYear(), ey2.exYear());
    }

}
