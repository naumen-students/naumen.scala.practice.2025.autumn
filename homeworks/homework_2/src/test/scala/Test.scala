import utest._

object Test extends TestSuite{

  val tests = Tests {
    'primeFactor - {
      assert(Exercises.primeFactor(6) ==Seq(2,3))
      assert(Exercises.primeFactor(18) == Seq(2,3))
      assert(Exercises.primeFactor(30) == Seq(2,3,5))
      assert(Exercises.primeFactor(49) == Seq(7))

      "sumOfDivBy3Or5" - {
        assert(Exercises.sumOfDivBy3Or5(1, 3) == 3L)
        assert(Exercises.sumOfDivBy3Or5(5, 9) == 20L)
        assert(Exercises.sumOfDivBy3Or5(0, 10) == 33L)
        assert(Exercises.sumOfDivBy3Or5(-5, 5) == 0L)
      }
      'sumScalars - {
        "basic example" - {
          val v1 = Exercises.Vector2D(1, 0)
          val v2 = Exercises.Vector2D(0, 1)
          val v3 = Exercises.Vector2D(2, 2)
          val v4 = Exercises.Vector2D(3, 0)


          assert(Exercises.sumScalars(v1, v2, v3, v4) == 6.0)
        }

        "parallel vectors" - {
          val a = Exercises.Vector2D(1, 1)
          val b = Exercises.Vector2D(2, 2)
          // scalar(a, b) = (1*2 + 1*2) = 2 + 2 = 4
          // sum = 4 + 4 = 8.0 (а не 16.0)
          assert(Exercises.sumScalars(a, b, a, b) == 8.0)
        }

        "perpendicular vectors" - {
          val a = Exercises.Vector2D(1, 0)
          val b = Exercises.Vector2D(0, 1)
          assert(Exercises.sumScalars(a, b, a, b) == 0.0)
        }
      }

      'sumCosines - {
        val v1 = Exercises.Vector2D(1, 0)
        val v2 = Exercises.Vector2D(0, 1)
        val v3 = Exercises.Vector2D(1, 1)
        val v4 = Exercises.Vector2D(1, -1)

        assert(Exercises.sumCosines(v1, v2, v3, v4) == 0.0)

        "parallel vectors" - {
          val a = Exercises.Vector2D(1, 0)
          val b = Exercises.Vector2D(2, 0)
          assert(Exercises.sumCosines(a, b, a, b) == 2.0) // cos = 1 + 1
        }

        "opposite vectors" - {
          val a = Exercises.Vector2D(1, 0)
          val b = Exercises.Vector2D(-1, 0)
          assert(Exercises.sumCosines(a, b, a, b) == -2.0) // cos = -1 + -1
        }
      }

      'sortByHeavyweight - {
        "basic example" - {
          val testBalls = Map(
            "Aluminum" -> (3, 2.6889),
            "Tungsten" -> (2, 19.35),
            "Graphite" -> (12, 2.1)
          )
          val result = Exercises.sortByHeavyweight(testBalls)
          assert(result == Seq("Aluminum", "Tungsten", "Graphite"))
        }

        "single ball" - {
          val singleBall = Map("Iron" -> (3, 7.874))
          val result = Exercises.sortByHeavyweight(singleBall)
          assert(result == Seq("Iron"))
        }

        "empty map" - {
          val emptyBalls = Map.empty[String, (Int, Double)]
          val result = Exercises.sortByHeavyweight(emptyBalls)
          assert(result == Seq.empty[String])
        }

        "default parameter" - {
          val result = Exercises.sortByHeavyweight()
          assert(result.nonEmpty)
          assert(result.size == Exercises.balls.size)
          val ballsWithMass = Exercises.balls.toSeq.map { case (name, (r, d)) =>
            (name, d * (4.0/3.0) * math.Pi * math.pow(r, 3))
          }
          val lightest = ballsWithMass.minBy(_._2)._1
          val heaviest = ballsWithMass.maxBy(_._2)._1
          assert(result.head == lightest)
          assert(result.last == heaviest)
        }

        "same mass balls" - {
          val ballsWithSameMass = Map(
            "Ball1" -> (2, 1.0),
            "Ball2" -> (1, 8.0)
          )
          val result = Exercises.sortByHeavyweight(ballsWithSameMass)
          assert(result.contains("Ball1"))
          assert(result.contains("Ball2"))
        }

        "light to heavy order" - {
          val simpleBalls = Map(
            "SmallHeavy" -> (1, 10.0),
            "LargeLight" -> (3, 1.0)
          )
          val result = Exercises.sortByHeavyweight(simpleBalls)
          assert(result == Seq("SmallHeavy", "LargeLight"))
        }
      }
    }
  }}